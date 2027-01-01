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
    checkGroup("ingredients", nutritionByItem.keys.toList() + nutritionGaps.keys)
    require(nutritionGaps.values.none { it.isBlank() })
    for ((item, options) in nutritionByItem) {
        require(options.isNotEmpty() && options.distinctBy { it.state.lowercase() }.size == options.size) { item.ref }
    }
    for ((item, portion) in portionsByItem) {
        require(portion.grams > 0 && portion.amount > 0 && portion.source.isNotBlank())
        require(nutritionByItem.getValue(item).any { it.state == portion.state }) { item.ref }
    }
    val foods = ingredients.map { it.item.entry as Ingredient }
    for (food in foods) {
        require(food.processing.isNotEmpty() && food.preparationRequirements.isNotEmpty())
        for (alias in food.aliases) require(resolve("ingredients", alias).entry == food) { "Shadowed alias $alias" }
    }
    val profiles = nutritionByItem.values.flatten()
    require(profiles.size == profiles.distinct().size && profiles.toSet() == NutritionProfiles.all.toSet())
    return mapOf("ingredients" to ingredients.size, "methods" to methods.size,
        "ingredientsWithNutrition" to nutritionByItem.size, "documentedNutritionGaps" to nutritionGaps.size,
        "nutritionCoveragePercent" to Math.round(1000.0 * nutritionByItem.size / foods.size) / 10.0,
        "frozenIngredients" to foods.count { it.storageType == StorageType.FROZEN },
        "rules" to rules.size, "principles" to applications.size, "nutritionProfiles" to profiles.size, "status" to "OK")
}
