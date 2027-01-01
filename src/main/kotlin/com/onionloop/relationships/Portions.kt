package com.onionloop.relationships

import com.onionloop.recipe.resolve

internal data class PortionKnowledge(
    val state: String, val unit: String, val amount: Double, val grams: Double, val source: String,
)

// USDA SR28 WEIGHT records. A US nutrition-label cup is approximated as 240 ml.
// Conversions apply only to the corresponding profile and edible portion.
internal val portionsByItem = buildMap {
    fun add(name: String, state: String, grams: Double, source: String, unit: String = "each", amount: Double = 1.0) {
        put(resolve("ingredients", name), PortionKnowledge(state, unit, amount, grams, "USDA SR28 " + source))
    }
    add("Chicken Egg", "Raw", 50.0, "01123 large")
    add("Banana", "Raw", 118.0, "09040 medium")
    add("Bread", "As Sold", 29.0, "18069 slice")
    add("White Rice", "Cooked", 158.0, "20445 cup", "ml", 240.0)
    add("Canola Oil", "Plain", 218.0, "04582 cup", "ml", 240.0)
    add("Olive Oil", "As Sold", 216.0, "04053 cup", "ml", 240.0)
    add("Sesame Oil", "As Sold", 218.0, "04058 cup", "ml", 240.0)
    add("Soy Sauce", "Shoyu", 255.0, "16123 cup", "ml", 240.0)
    add("Lime", "Juice", 242.0, "09160 cup", "ml", 240.0)
    add("Water", "As Sold", 1000.0, "14411 litre", "ml", 1000.0)
    add("Coconut Milk", "As Sold", 226.0, "12118 cup", "ml", 240.0)
    add("Salt", "As Sold", 6.0, "02047 tsp", "ml", 5.0)
    add("Paprika", "Dry", 2.3, "02028 tsp", "ml", 5.0)
    add("Curry Powder", "Dry", 2.0, "02015 tsp", "ml", 5.0)
    add("Rice Vinegar", "Plain", 238.0, "02053 distilled vinegar cup proxy", "ml", 240.0)
    add("Mayonnaise", "Regular", 220.0, "04025 cup", "ml", 240.0)
    add("Peanut Butter", "As Sold", 258.0, "16098 cup", "ml", 240.0)
    add("Milk", "As Sold", 244.0, "01077 cup", "ml", 240.0)
}
