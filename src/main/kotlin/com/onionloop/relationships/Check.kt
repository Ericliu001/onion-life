package com.onionloop.relationships

import com.onionloop.catalog.nutrition.NutritionProfiles
import com.onionloop.recipe.*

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
    val profiles = nutritionByItem.values.flatten()
    require(profiles.size == profiles.distinct().size && profiles.toSet() == NutritionProfiles.all.toSet())
    return mapOf("ingredients" to ingredients.size, "methods" to methods.size,
        "rules" to rules.size, "principles" to applications.size, "nutritionProfiles" to profiles.size, "status" to "OK")
}
