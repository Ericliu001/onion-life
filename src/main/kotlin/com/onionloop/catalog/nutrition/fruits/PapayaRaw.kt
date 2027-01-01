package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val papayaRaw = Nutrition(
    name = "Papaya, Raw",
    state = "Raw",
    foodState = "Papayas, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 43.0,
    proteinGrams = 0.47,
    carbohydrateGrams = 10.82,
    sugarGrams = 7.82,
    fatGrams = 0.26,
    saturatedFatGrams = 0.081,
    fibreGrams = 1.7,
    sodiumMg = 8.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 60.9),
    minerals = mapOf("Calcium (mg)" to 20.0, "Iron (mg)" to 0.25, "Potassium (mg)" to 182.0),
    source = "USDA SR28 NDB 09226, https://fdc.nal.usda.gov/download-datasets/",
)
