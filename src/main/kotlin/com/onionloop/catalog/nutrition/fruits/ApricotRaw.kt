package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val apricotRaw = Nutrition(
    name = "Apricot, Raw",
    state = "Raw",
    foodState = "Apricots, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 48.0,
    proteinGrams = 1.4,
    carbohydrateGrams = 11.12,
    sugarGrams = 9.24,
    fatGrams = 0.39,
    saturatedFatGrams = 0.027,
    fibreGrams = 2.0,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 10.0),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.39, "Potassium (mg)" to 259.0),
    source = "USDA SR28 NDB 09021, https://fdc.nal.usda.gov/download-datasets/",
)
