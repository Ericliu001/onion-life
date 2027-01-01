package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val gingerRaw = Nutrition(
    name = "Ginger, Raw",
    state = "Raw",
    foodState = "Ginger root, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 80.0,
    proteinGrams = 1.82,
    carbohydrateGrams = 17.77,
    sugarGrams = 1.7,
    fatGrams = 0.75,
    saturatedFatGrams = 0.203,
    fibreGrams = 2.0,
    sodiumMg = 13.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.0),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.6, "Potassium (mg)" to 415.0),
    source = "USDA SR28 NDB 11216, https://fdc.nal.usda.gov/download-datasets/",
)
