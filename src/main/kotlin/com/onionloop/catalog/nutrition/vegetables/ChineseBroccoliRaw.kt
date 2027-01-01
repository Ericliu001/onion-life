package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chineseBroccoliRaw = Nutrition(
    name = "Chinese Broccoli, Raw",
    state = "Raw",
    foodState = "Broccoli, chinese, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 30.0,
    proteinGrams = 1.2,
    carbohydrateGrams = 4.67,
    sugarGrams = 0.88,
    fatGrams = 0.76,
    saturatedFatGrams = 0.116,
    fibreGrams = 2.6,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 29.6),
    minerals = mapOf("Calcium (mg)" to 105.0, "Iron (mg)" to 0.59, "Potassium (mg)" to 274.0),
    source = "USDA SR28 NDB 11994, https://fdc.nal.usda.gov/download-datasets/",
)
