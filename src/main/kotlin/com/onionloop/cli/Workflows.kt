package com.onionloop.cli

import java.io.File

// Keep templates out of discovery and never interpret a supplied name as a path.
private val workflows = mapOf(
    "RequestToDish" to File("workflows/recipe/request-to-dish.md"),
    "DishToRecipe" to File("workflows/recipe/dish-to-recipe.md"),
    "IngredientToMeals" to File("workflows/recipe/ingredient-to-meals.md"),
    "RequestToMealPlan" to File("workflows/recipe/request-to-meal-plan.md")
)

internal fun listWorkflows(query: String): Map<String, String> =
    workflows.mapValues { (_, file) ->
        readWorkflow(file).lineSequence().first { it.isNotBlank() && !it.startsWith("#") }
    }.filter { (name, summary) -> "$name $summary".contains(query.trim(), ignoreCase = true) }

internal fun showWorkflow(name: String): String {
    val file = requireNotNull(workflows[name]) { "Unknown workflow '$name'. Run listWorkflows." }
    return readWorkflow(file).trimEnd()
}

private fun readWorkflow(file: File): String {
    require(file.isFile && file.canRead()) { "Cannot read $file" }
    return file.readText()
}
