package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val orangeRaw = Nutrition(
    name = "Orange, Raw",
    state = "Raw",
    foodState = "Oranges, raw, all commercial varieties",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 47.0,
    proteinGrams = 0.94,
    carbohydrateGrams = 11.75,
    sugarGrams = 9.35,
    fatGrams = 0.12,
    saturatedFatGrams = 0.015,
    fibreGrams = 2.4,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 53.2),
    minerals = mapOf("Calcium (mg)" to 40.0, "Iron (mg)" to 0.1, "Potassium (mg)" to 181.0),
    source = "USDA SR28 NDB 09200, https://fdc.nal.usda.gov/download-datasets/",
)
