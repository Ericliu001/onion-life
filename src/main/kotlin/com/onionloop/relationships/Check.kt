package com.onionloop.relationships

import com.onionloop.catalog.nutrition.NutritionProfiles
import com.onionloop.recipe.*
import com.onionloop.model.Ingredient
import com.onionloop.model.StorageType

internal fun checkKnowledge(): Map<String, Any> {
    fun checkGroup(group: String, registered: List<Item>) {
        val catalog = items.filter { it.group == group }
        require(registered.distinct().size == registered.size) { "Duplicate $group knowledge" }
        require(catalog.toSet() == registered.toSet()) { "Missing $group: ${(catalog - registered.toSet()).map { it.ref }}" }
    }
    checkGroup("ingredients", ingredients.map { it.item })
    checkGroup("ingredients", planning.map { it.item })
    checkGroup("methods", methods.map { it.item })
    checkGroup("principles", applications.map { it.principle })
    require(ingredients.all { it.functions.isNotEmpty() && it.prepMinutes >= 0 })
    require(capabilities.keys == Capability.entries.toSet() && capabilities.values.all { it.isNotEmpty() })
    require(rules.distinctBy { it.property to it.transformation }.size == rules.size) { "Duplicate transformation rule" }
    for (rule in rules) {
        require(ingredients.any { rule.property in it.properties } && methods.any { rule.transformation in it.transformations }) {
            "Unreachable transformation rule: $rule"
        }
    }
    for ((item, portion) in portionsByItem) {
        require(portion.grams > 0 && portion.amount > 0 && portion.source.isNotBlank())
        require((item.entry as Ingredient).nutritionProfiles.any { it.state == portion.state }) { item.ref }
    }
    val foods = ingredients.map { it.item.entry as Ingredient }
    for (food in foods) {
        require(food.purchaseOptions.distinct().size == food.purchaseOptions.size) { "Duplicate pack for ${food.name}" }
        for (option in food.purchaseOptions) {
            amount("${option.quantity} ${option.unit}")
        }
        require(food.processing.isNotEmpty() && food.preparationRequirements.isNotEmpty())
        for (alias in food.aliases) require(resolve("ingredients", alias).entry == food) { "Shadowed alias $alias" }
    }
    val covered = foods.count { it.hasNutrition }
    return mapOf("ingredients" to ingredients.size, "methods" to methods.size,
        "ingredientsWithNutrition" to covered, "documentedNutritionGaps" to (foods.size - covered),
        "nutritionCoveragePercent" to Math.round(1000.0 * covered / foods.size) / 10.0,
        "frozenIngredients" to foods.count { it.storageType == StorageType.FROZEN },
        "rules" to rules.size, "principles" to applications.size, "nutritionProfiles" to NutritionProfiles.all.size, "status" to "OK")
}
