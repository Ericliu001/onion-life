package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val kiwiRaw = Nutrition(
    name = "Kiwi, Raw",
    state = "Raw",
    foodState = "Kiwifruit, green, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 61.0,
    proteinGrams = 1.14,
    carbohydrateGrams = 14.66,
    sugarGrams = 8.99,
    fatGrams = 0.52,
    saturatedFatGrams = 0.029,
    fibreGrams = 3.0,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 92.7),
    minerals = mapOf("Calcium (mg)" to 34.0, "Iron (mg)" to 0.31, "Potassium (mg)" to 312.0),
    source = "USDA SR28 NDB 09148, https://fdc.nal.usda.gov/download-datasets/",
)
