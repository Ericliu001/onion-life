package com.onionloop.evaluation

import com.onionloop.discovery.candidates
import com.onionloop.discovery.simplifications
import com.onionloop.knowledge.*
import com.onionloop.knowledge.CulinaryFunction.*
import com.onionloop.recipe.*
import java.math.BigDecimal
import java.math.RoundingMode

private val targets = mapOf("minimumProteinGrams" to "Protein (g)", "minimumFibreGrams" to "Fibre (g)",
    "maximumSodiumMg" to "Sodium (mg)", "minimumEnergyKcal" to "Energy (kcal)", "maximumEnergyKcal" to "Energy (kcal)")

private fun Plan.nutritionReport(settings: Settings): Map<String, Any> {
    val result = calculateNutrition()
    val checks = settings.targets.mapValues { (key, target) ->
        val nutrient = requireNotNull(targets[key]) { "Unknown nutrition target $key" }
        val actual = result.perServing[nutrient]
        when {
            actual == null -> "unknown"
            key.startsWith("minimum") && actual < target -> "below $target"
            key.startsWith("maximum") && actual > target -> "above $target"
            else -> "meets $target"
        }
    }
    val rounded = result.perServing.mapValues { (_, value) ->
        value?.let { BigDecimal.valueOf(it).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString().toDouble() }
    }
    val missing = buildSet {
        if (checks["minimumFibreGrams"]?.startsWith("below") == true) add(FIBRE)
        if (checks["minimumProteinGrams"]?.startsWith("below") == true) add(PROTEIN)
    }
    val additions = if (missing.isEmpty() || shoppingList().size >= (settings.number("maxIngredients") ?: Int.MAX_VALUE))
        emptyList() else candidates(missing, shoppingList().keys + settings.excluded, settings.number("maxPrepMinutes") ?: 2)
            .take(3).map { it.item.ref }
    return mapOf("perServing" to rounded, "gaps" to result.gaps, "targets" to checks, "optionsToConsider" to additions)
}

private fun Plan.simplify(foods: List<IngredientKnowledge>, settings: Settings) = buildList {
    addAll(simplifications(foods, settings))
    val cutting = steps.withIndex().filter { (_, step) -> step.methods.any { it.entry.name == "Slicing" } }
    if (cutting.size > 1) add("Group compatible slicing from steps ${cutting.map { it.index + 1 }}. Keep raw and ready-to-eat prep separate.")
    for ((i, step) in steps.withIndex()) {
        val passive = step.minutes - (step.activeMinutes ?: step.minutes)
        val next = steps.getOrNull(i + 1) ?: continue
        if (passive >= next.minutes && next.start >= step.end && next.inputs.isEmpty() &&
            !next.cooking && next.resources.none { it in step.resources }) {
            add("If supervision permits, do step ${i+2} during the passive time in step ${i+1}.")
        }
    }
    val cookware = steps.flatMap { it.resources }.distinct().filter { it.kind == "Cookware" }
    if (cookware.size > 1) add("Check whether sequential steps can share a clean vessel with the required capabilities.")
    if (steps.any { s -> s.methods.any { it.entry.name == "Mixing" } })
        add("If suitable, mix in the serving bowl to avoid another bowl.")
    foods.forEach { food -> food.tip?.let { add("${food.item.entry.name} — $it") } }
}

internal fun evaluate(task: String, plan: Plan, settings: Settings): Map<String, Any> = buildMap {
    put("recipe", plan.name)
    put("servings", plan.servings)
    val foods = plan.shoppingList().keys.map { item -> ingredients.single { it.item == item } }
    val full = task == "evaluateRecipe" || task == "compareRecipes"
    if (full || task == "evaluateEffort") put("effort", plan.effort(settings))
    if (full || task == "evaluateNutrition") put("nutrition", plan.nutritionReport(settings))
    if (full || task == "suggestSimplifications") put("suggestions", plan.simplify(foods, settings))
    if (full) {
        put("contributions", foods.associate { it.item.ref to it.functions })
        put("excludedIngredients", foods.filter { it.item in settings.excluded }.map { it.item.ref })
        val roles = foods.flatMap { it.functions }.toSet()
        put("possibleIssues", buildList {
            for ((i, step) in plan.steps.withIndex()) {
                for (method in methods.filter { it.item in step.methods && it.item.kind == "CookingMethod" }) {
                    val missing = method.missing(step.resources)
                    if (missing.isNotEmpty()) add("Step ${i+1} — check equipment for ${method.name}: $missing")
                }
                if (step.methods.any { it.entry.name in setOf("Pan Roasting", "Stir Frying") } &&
                    foods.any { it.item in step.ingredients && MOISTURE in it.functions }) {
                    add("Step ${i+1} — wet ingredients may steam. Leave room for evaporation.")
                }
            }
        })
        put("guidance", guidance(roles, plan.steps.any { it.cooking })
            .associate { it.name to it.advice })
    }
}
