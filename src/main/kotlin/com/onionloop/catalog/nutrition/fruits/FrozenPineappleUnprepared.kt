package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenPineappleUnprepared = Nutrition(
    name = "Frozen Pineapple, Unprepared",
    state = "Unprepared",
    foodState = "Pineapple, raw, all varieties",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 50.0,
    proteinGrams = 0.54,
    carbohydrateGrams = 13.12,
    sugarGrams = 9.85,
    fatGrams = 0.12,
    saturatedFatGrams = 0.009,
    fibreGrams = 1.4,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 47.8),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.29, "Potassium (mg)" to 109.0),
    source = "USDA SR28 NDB 09266, https://fdc.nal.usda.gov/download-datasets/",
)
