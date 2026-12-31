package com.onionloop.discovery

import com.onionloop.catalog.nutrition.NutritionProfiles
import com.onionloop.knowledge.*
import com.onionloop.knowledge.CulinaryFunction.*
import com.onionloop.model.Ingredient
import com.onionloop.model.Technique
import com.onionloop.recipe.*

internal fun checkKnowledge(): Map<String, Any> {
    fun checkGroup(group: String, registered: List<Item>) {
        val catalog = items.filter { it.group == group }
        require(registered.distinct().size == registered.size) { "Duplicate $group knowledge" }
        require(catalog.toSet() == registered.toSet()) { "Missing $group: ${(catalog - registered.toSet()).map { it.ref }}" }
    }
    checkGroup("ingredients", ingredients.map { it.item })
    checkGroup("methods", methods.map { it.item })
    checkGroup("principles", applications.map { it.principle })
    require(ingredients.all { it.functions.isNotEmpty() && it.prepMinutes >= 0 })
    require(capabilities.keys == Capability.entries.toSet() && capabilities.values.all { it.isNotEmpty() })
    val profiles = nutritionByItem.values.flatten()
    require(profiles.size == profiles.distinct().size && profiles.toSet() == NutritionProfiles.all.toSet())
    return mapOf("ingredients" to ingredients.size, "methods" to methods.size,
        "principles" to applications.size, "nutritionProfiles" to profiles.size, "status" to "OK")
}

internal fun equipmentFor(method: Item) = methods.single { it.item == method }.required.associate { need ->
    need.name to capabilities.getValue(need).map { it.ref }
}

private fun IngredientKnowledge.summary(requested: Set<CulinaryFunction>) = buildMap<String, Any> {
    val food = item.entry as Ingredient
    put("ingredient", item.ref)
    if (requested.isNotEmpty()) put("matches", functions.intersect(requested))
    put("functions", functions)
    put("typicalQuantity", food.typicalQuantity)
    put("prepMinutes", prepMinutes)
    put("preparation", food.preparation)
    tip?.let { put("tip", it) }
    put("precautions", food.precautions)
    nutritionByItem[item]?.let { profiles -> put("profiles", profiles.map { "${it.name} (${it.foodState})" }) }
}

internal fun candidates(wanted: Set<CulinaryFunction>, skip: Collection<Item>, maxPrep: Int) =
    ingredients.filter { food ->
        food.item !in skip && food.prepMinutes <= maxPrep &&
            (wanted.isEmpty() || food.functions.any(wanted::contains))
    }.sortedWith(compareByDescending<IngredientKnowledge> { it.functions.intersect(wanted).size }
        .thenBy { it.prepMinutes }.thenBy { it.item.entry.name })

private fun matchingMethods(settings: Settings, context: Boolean): List<Map<String, Any>> {
    val available = settings.items("equipment")
    val benefits = settings.functions("benefits")
    return methods.filter { method ->
        method.effort <= settings.maxEffort && (benefits.isEmpty() || method.benefits.any(benefits::contains)) &&
            (settings.number("maxCookingVessels") != 0 || Capability.PAN !in method.required) &&
            (available.isEmpty() || method.required.isEmpty() || method.required.first() !in method.missing(available)) &&
            (!context || method.name != "Scrambling" || settings.items("ingredients").any { it.kind == "Egg" })
    }.sortedBy { it.missing(available).size }.map { method ->
        val technique = method.item.entry as Technique
        buildMap {
            put("method", method.item.ref)
            put("benefits", method.benefits)
            put("effort", method.effort)
            put("duration", technique.duration)
            if (method.item.kind == "CookingMethod") {
                put("heat", technique.heatLevel)
                put("done", technique.completionIndicators)
            }
            put("needs", method.missing(available).map { need ->
                capabilities.getValue(need).joinToString(" or ") { it.entry.name }
            })
        }
    }
}

internal fun discover(task: String, settings: Settings): Map<String, Any> = buildMap {
    val context = task == "getCookingContext"
    val selected = settings.items("ingredients")
    require(selected.none { it in settings.excluded }) { "An ingredient is both selected and excluded" }
    val base = selected.map { item -> ingredients.single { it.item == item } }
    val roles = base.flatMap { it.functions }.toSet()
    val limit = settings.number("limit") ?: if (context) 5 else 20
    if (task == "findMethods") {
        put("methods", matchingMethods(settings, false).take(limit))
        return@buildMap
    }
    val explicit = settings.functions("functions")
    val wanted = if (!context || explicit.isNotEmpty()) explicit else
        setOf(FRESHNESS, CRUNCH, ACIDITY, UMAMI, FRAGRANCE, COLOUR, PROTEIN, FIBRE, CARBOHYDRATE, SALTINESS) - roles
    val basePrep = base.sumOf { it.prepMinutes }
    val time = listOfNotNull(settings.number("maxActiveMinutes"), settings.number("maxElapsedMinutes")).minOrNull()
    val prepBudget = minOf(settings.number("maxPrepMinutes") ?: Int.MAX_VALUE, time?.minus(basePrep) ?: Int.MAX_VALUE)
    val remaining = settings.number("maxIngredients")?.minus(base.size)
    require(remaining == null || remaining >= 0) { "Selected ingredients exceed maxIngredients" }
    val matches = if (remaining == 0 || (context && wanted.isEmpty())) emptyList() else candidates(wanted, selected + settings.excluded, prepBudget)
    if (context) {
        put("profile", settings.profile - "constraints")
        put("estimatedBasePrepMinutes", basePrep)
        if (prepBudget < 0) put("warning", "Estimated preparation alone exceeds the time budget.")
        put("excluded", settings.excluded.map { it.ref })
        put("limits", settings.limits + ("maxEffort" to settings.maxEffort))
        put("equipment", settings.items("equipment").map { it.ref })
        put("selected", base.map { it.summary(emptySet()) })
        remaining?.let { put("remainingIngredientSlots", it) }
        put("simplify", simplifications(base, settings) + buildList {
            add("Use existing ingredients first. Choose additions only if worth the work.")
            add("Combine compatible prep in the serving bowl.")
            if (settings.number("maxCookingVessels") != 0) add("Reuse one pan sequentially when practical.")
        })
    }
    put("requestedFunctions", wanted)
    val shortlist = if (context && explicit.isEmpty()) diverse(matches, wanted, limit) else matches.take(limit)
    put("alternatives", shortlist.map { it.summary(wanted) })
    put("matchCount", matches.size)
    put("coverage", "Estimated prep per serving excludes cooking. Functions describe possibilities, not guaranteed effects.")
    if (context) {
        val techniques = matchingMethods(settings, true)
        put("methods", techniques)
        val canBrown = techniques.any { it["heat"] != null }
        put("guidance", guidance(roles.ifEmpty { shortlist.flatMap { it.functions }.toSet() }, canBrown).take(4).associate { it.name to it.advice })
        put("safety", "[FoodSafetyRule: Prevent Cross-Contamination] Separate raw and ready-to-eat preparation. Check allergies separately.")
    }
}

// For an open-ended request, cover missing functions before repeating similar options.
private fun diverse(matches: List<IngredientKnowledge>, wanted: Set<CulinaryFunction>, limit: Int) = buildList {
    val remaining = matches.toMutableList()
    val uncovered = wanted.toMutableSet()
    while (size < limit && remaining.isNotEmpty() && uncovered.isNotEmpty()) {
        val next = remaining.maxBy { food -> food.functions.count(uncovered::contains) }
        if (!uncovered.removeAll(next.functions)) break
        add(next)
        remaining.remove(next)
    }
    addAll(remaining.take(limit - size))
}
