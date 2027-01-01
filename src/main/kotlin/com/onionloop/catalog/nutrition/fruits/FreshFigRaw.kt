package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val freshFigRaw = Nutrition(
    name = "Fresh Fig, Raw",
    state = "Raw",
    foodState = "Figs, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 74.0,
    proteinGrams = 0.75,
    carbohydrateGrams = 19.18,
    sugarGrams = 16.26,
    fatGrams = 0.3,
    saturatedFatGrams = 0.06,
    fibreGrams = 2.9,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.0),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 0.37, "Potassium (mg)" to 232.0),
    source = "USDA SR28 NDB 09089, https://fdc.nal.usda.gov/download-datasets/",
)
