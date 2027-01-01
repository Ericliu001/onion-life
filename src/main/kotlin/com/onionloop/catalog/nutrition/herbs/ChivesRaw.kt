package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chivesRaw = Nutrition(
    name = "Chives, Raw",
    state = "Raw",
    foodState = "Chives, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 30.0,
    proteinGrams = 3.27,
    carbohydrateGrams = 4.35,
    sugarGrams = 1.85,
    fatGrams = 0.73,
    saturatedFatGrams = 0.146,
    fibreGrams = 2.5,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 58.1),
    minerals = mapOf("Calcium (mg)" to 92.0, "Iron (mg)" to 1.6, "Potassium (mg)" to 296.0),
    source = "USDA SR28 NDB 11156, https://fdc.nal.usda.gov/download-datasets/",
)
