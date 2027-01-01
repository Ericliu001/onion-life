package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val zucchiniRaw = Nutrition(
    name = "Zucchini, Raw",
    state = "Raw",
    foodState = "Squash, summer, zucchini, includes skin, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 17.0,
    proteinGrams = 1.21,
    carbohydrateGrams = 3.11,
    sugarGrams = 2.5,
    fatGrams = 0.32,
    saturatedFatGrams = 0.084,
    fibreGrams = 1.0,
    sodiumMg = 8.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 17.9),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.37, "Potassium (mg)" to 261.0),
    source = "USDA SR28 NDB 11477, https://fdc.nal.usda.gov/download-datasets/",
)
