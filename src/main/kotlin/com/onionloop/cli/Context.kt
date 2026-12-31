package com.onionloop.cli

import com.onionloop.catalog.Registry
import com.onionloop.catalog.nutrition.NutritionProfiles
import com.onionloop.model.*
import java.io.File

internal data class Item(val kind: String, val entry: Prompt) {
    val ref get() = "[$kind: ${entry.name}]"
    val group get() = when (entry) {
        is Ingredient -> "ingredients"
        is Appliance, is Cookware, is KitchenTool, is Consumable -> "equipment"
        is Technique -> "methods"
        is FoodSafetyRule -> "safety"
        is CulinaryPrinciple -> "principles"
        else -> null
    }
}

private val items = Registry.catalogs.flatMap { catalog -> catalog.all.map { Item(catalog.kind, it) } }

internal fun resolve(group: String, query: String): Item {
    val name = query.substringAfter(':').trim()
    val candidates = items.filter { it.group == group &&
        (':' !in query || it.kind.equals(query.substringBefore(':').trim(), true)) }
    val matches = candidates.filter { it.entry.name.equals(name, true) }.ifEmpty {
        candidates.filter { (it.entry as? Ingredient)?.aliases.orEmpty().any { alias -> alias.equals(name, true) } }
    }
    require(matches.isNotEmpty()) { "Unknown $group entry '$query'. Use getInventory." }
    require(matches.size == 1) { "Ambiguous '$query'. Qualify with Kind: Name from ${matches.map { it.ref }}" }
    return matches.single()
}

// Suggestions are contextual alternatives, never automatic replacements or catalog links.
private val substitutions = mapOf(
    "Canola Oil" to "Vegetable Oil for pan frying, same volume",
    "Vegetable Oil" to "Canola Oil for pan frying, same volume",
    "White Rice" to "Jasmine Rice for a rice bowl, match cooked weight",
    "Jasmine Rice" to "White Rice for a rice bowl, match cooked weight",
    "Bok Choy" to "Cabbage, slice finely and allow more cooking time",
    "Spinach" to "Bok Choy, cook stems before leaves",
    "Tomato" to "Canned Tomatoes for sauces, reduce excess liquid and check salt",
    "Soy Sauce" to "Fish Sauce for savoury seasoning, start with less and check fish allergy and diet",
    "Chicken Egg" to "Tofu for a scramble, crumble firm tofu and check soy allergy",
    "Rice Vinegar" to "Apple Cider Vinegar, start with less and taste",
    "Canned Chickpeas" to "Canned Kidney Beans for salads, drain and rinse",
)

private fun profile(options: Map<String, String>): String {
    val file = File(options["profile"] ?: "preferences.yaml")
    if ("profile" !in options && !file.exists()) return ""
    val data = readYaml(file)
    fun describe(value: Any?): String = when (value) {
        is List<*> -> value.joinToString { scalar(it) }
        else -> scalar(value)
    }
    return data.entries.joinToString("\n", prefix = "Personal preferences\n", postfix = "\n\n") { (key, value) ->
        if (value is Map<*, *>) value.entries.joinToString("\n") { "$key.${it.key}: ${describe(it.value)}" }
        else "$key: ${describe(value)}"
    }
}

internal fun inventory(options: Map<String, String>) = profile(options) +
    Registry.catalogs.joinToString("\n") { catalog ->
        val names = catalog.all.joinToString { "\"${it.name.replace("\"", "\\\"")}\"" }
        "${catalog.plural}: [$names]"
    }

private val defaults = setOf("preparation", "cookingBehaviour", "typicalQuantity", "notes", "precautions",
    "usage", "limitations", "procedure", "heatLevel", "duration", "completionIndicators", "commonMistakes",
    "requirements", "verification", "practicalApplications", "substitutions", "nutrition")

internal fun recipeContext(options: Map<String, String>): String {
    val selected = items.mapNotNull { it.group }.distinct().flatMap { group ->
        options[group]?.split(',').orEmpty().map { resolve(group, it) }
    }.distinct()
    require(selected.isNotEmpty()) { "Specify ingredients, equipment, methods, safety or principles" }
    val keys = options["fields"]?.split(',')?.map(String::trim) ?: defaults
    val available = selected.flatMap { it.entry.fields().keys }.toMutableSet()
    if (selected.any { it.entry is Ingredient }) available += setOf("nutrition", "substitutions", "nutrients")
    require("fields" !in options || keys.all { it in available }) { "Unknown fields: ${keys - available}" }
    return profile(options) + selected.joinToString("\n\n") { item ->
        val fields = item.entry.fields().toMutableMap()
        if (item.entry is Ingredient) {
            fields["substitutions"] = substitutions[item.entry.name] ?: "No suggestion recorded"
            val profiles = NutritionProfiles.all.filter { it.name.substringBefore(',') == item.entry.name }
            fields["nutrition"] = profiles
                .joinToString { "${it.name} (${it.foodState})" }.ifEmpty { "No profile" }
            if ("nutrients" in keys) {
                fields["nutrients"] = profiles.joinToString("\n") { it.toPrompt() }.ifEmpty { "No profile" }
            }
        }
        (listOf(item.ref) + keys.mapNotNull { key -> fields[key]?.let { "$key: $it" } }).joinToString("\n")
    }
}
