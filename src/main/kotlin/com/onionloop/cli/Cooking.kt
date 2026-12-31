package com.onionloop.cli

import com.google.gson.GsonBuilder
import com.onionloop.context.ContextEngine
import com.onionloop.discovery.*
import com.onionloop.evaluation.evaluate
import com.onionloop.knowledge.*
import com.onionloop.recipe.*
import java.io.File

internal val planningCommands = setOf("getCookingContext", "findIngredients", "findMethods",
    "findEquipment", "checkKnowledge", "evaluateRecipe", "evaluateEffort", "evaluateNutrition",
    "suggestSimplifications", "compareRecipes")

private fun render(value: Any?, indent: String = ""): String = when (value) {
    is Map<*, *> -> if (value.isEmpty()) "none" else value.entries.joinToString("\n") { (key, entry) ->
        val nested = entry is Map<*, *> || (entry is List<*> && entry.firstOrNull() is Map<*, *>)
        "$indent$key:" + if (nested) "\n" + render(entry, "$indent  ") else " " + render(entry, indent)
    }
    is Collection<*> -> when {
        value.isEmpty() -> "none"
        value.first() is Map<*, *> -> value.joinToString("\n") { render(it, "$indent  ").replaceFirst("$indent  ", "$indent- ") }
        value.any { it.toString().length > 60 } -> value.joinToString("\n", prefix = "\n") { "$indent  - $it" }
        else -> value.joinToString()
    }
    null -> "unknown"
    else -> value.toString()
}

internal fun cookingCommand(task: String, options: Map<String, String>): String {
    fun required(key: String) = requireNotNull(options[key]?.takeIf(String::isNotBlank)) { "Missing -P$key" }
    fun analyse(path: String) = evaluate(task, parsePlan(readYaml(File(path))), Settings(options))
    val result = when (task) {
        "checkKnowledge" -> checkKnowledge()
        "findEquipment" -> equipmentFor(resolve("methods", required("method")))
        "compareRecipes" -> {
            val paths = required("files").split(',').map { it.trim() }
            require(paths.size >= 2 && paths.none { it.isEmpty() }) { "Supply at least two YAML files" }
            mapOf("recipes" to paths.map { mapOf("file" to it) + analyse(it) })
        }
        "getCookingContext" -> if ("decision" in options) ContextEngine.context(options) else {
            require(options.keys.none { it in setOf("file", "step", "priorities", "methods") }) {
                "Use -Pdecision with file, step, priorities or methods"
            }
            discover(task, Settings(options))
        }
        "findMethods", "findIngredients" -> discover(task, Settings(options))
        else -> analyse(required("file"))
    }
    return when (options["format"] ?: "text") {
        "text" -> render(result)
        "json" -> GsonBuilder().serializeNulls().disableHtmlEscaping().create().toJson(result)
        else -> throw IllegalArgumentException("Use -Pformat=text or json")
    }
}
