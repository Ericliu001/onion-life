package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val okraRaw = Nutrition(
    name = "Okra, Raw",
    state = "Raw",
    foodState = "Okra, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 33.0,
    proteinGrams = 1.93,
    carbohydrateGrams = 7.45,
    sugarGrams = 1.48,
    fatGrams = 0.19,
    saturatedFatGrams = 0.026,
    fibreGrams = 3.2,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 23.0),
    minerals = mapOf("Calcium (mg)" to 82.0, "Iron (mg)" to 0.62, "Potassium (mg)" to 299.0),
    source = "USDA SR28 NDB 11278, https://fdc.nal.usda.gov/download-datasets/",
)
