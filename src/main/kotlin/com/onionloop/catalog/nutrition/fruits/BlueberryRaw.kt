package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val blueberryRaw = Nutrition(
    name = "Blueberry, Raw",
    state = "Raw",
    foodState = "Blueberries, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 57.0,
    proteinGrams = 0.74,
    carbohydrateGrams = 14.49,
    sugarGrams = 9.96,
    fatGrams = 0.33,
    saturatedFatGrams = 0.028,
    fibreGrams = 2.4,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 9.7),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.28, "Potassium (mg)" to 77.0),
    source = "USDA SR28 NDB 09050, https://fdc.nal.usda.gov/download-datasets/",
)
