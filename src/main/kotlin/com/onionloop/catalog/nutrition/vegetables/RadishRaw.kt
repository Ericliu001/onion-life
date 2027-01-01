package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val radishRaw = Nutrition(
    name = "Radish, Raw",
    state = "Raw",
    foodState = "Radishes, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 16.0,
    proteinGrams = 0.68,
    carbohydrateGrams = 3.4,
    sugarGrams = 1.86,
    fatGrams = 0.1,
    saturatedFatGrams = 0.032,
    fibreGrams = 1.6,
    sodiumMg = 39.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 14.8),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.34, "Potassium (mg)" to 233.0),
    source = "USDA SR28 NDB 11429, https://fdc.nal.usda.gov/download-datasets/",
)
