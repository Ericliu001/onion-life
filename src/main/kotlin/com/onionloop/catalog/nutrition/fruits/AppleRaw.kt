package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val appleRaw = Nutrition(
    name = "Apple, Raw",
    state = "Raw",
    foodState = "Apples, raw, with skin",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 52.0,
    proteinGrams = 0.26,
    carbohydrateGrams = 13.81,
    sugarGrams = 10.39,
    fatGrams = 0.17,
    saturatedFatGrams = 0.028,
    fibreGrams = 2.4,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.6),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.12, "Potassium (mg)" to 107.0),
    source = "USDA SR28 NDB 09003, https://fdc.nal.usda.gov/download-datasets/",
)
