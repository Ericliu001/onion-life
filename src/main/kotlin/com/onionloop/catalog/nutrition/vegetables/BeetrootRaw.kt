package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val beetrootRaw = Nutrition(
    name = "Beetroot, Raw",
    state = "Raw",
    foodState = "Beets, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 43.0,
    proteinGrams = 1.61,
    carbohydrateGrams = 9.56,
    sugarGrams = 6.76,
    fatGrams = 0.17,
    saturatedFatGrams = 0.027,
    fibreGrams = 2.8,
    sodiumMg = 78.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.9),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.8, "Potassium (mg)" to 325.0),
    source = "USDA SR28 NDB 11080, https://fdc.nal.usda.gov/download-datasets/",
)
