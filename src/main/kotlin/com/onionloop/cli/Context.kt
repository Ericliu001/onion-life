package com.onionloop.cli

import com.onionloop.recipe.*
import com.onionloop.catalog.Registry
import com.onionloop.discovery.candidates
import com.onionloop.knowledge.*
import com.onionloop.model.*
import java.io.File

private fun alternatives(item: Item, excluded: List<Item>): String {
    if (item.kind == "LeaveningAgent") return "Check the recipe chemistry before changing leavening"
    val functions = ingredients.single { it.item == item }.functions
    // A shared flavour cannot establish that two ingredients behave alike when cooked.
    val matches = candidates(functions, excluded + item, Int.MAX_VALUE)
        .filter { it.functions.containsAll(functions) && it.item.kind == item.kind }
        .sortedBy { it.functions.size - functions.size }
        .take(3)
    if (matches.isEmpty()) return "No full function match recorded"
    return "Shared functions $functions — ${matches.joinToString { it.item.entry.name }}. Check technique, amounts and allergens."
}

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
    val excluded = if ("substitutions" in keys) Settings(options).excluded else emptyList()
    return profile(options) + selected.joinToString("\n\n") { item ->
        val fields = item.entry.fields().toMutableMap()
        if (item.entry is Ingredient) {
            if ("substitutions" in keys) fields["substitutions"] = alternatives(item, excluded)
            val profiles = nutritionByItem[item].orEmpty()
            fields["nutrition"] = profiles
                .joinToString { "${it.name} (${it.foodState})" }.ifEmpty { "No profile" }
            if ("nutrients" in keys) {
                fields["nutrients"] = profiles.joinToString("\n") { it.toPrompt() }.ifEmpty { "No profile" }
            }
        }
        (listOf(item.ref) + keys.mapNotNull { key -> fields[key]?.let { "$key: $it" } }).joinToString("\n")
    }
}
