package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val peachRaw = Nutrition(
    name = "Peach, Raw",
    state = "Raw",
    foodState = "Peaches, yellow, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 39.0,
    proteinGrams = 0.91,
    carbohydrateGrams = 9.54,
    sugarGrams = 8.39,
    fatGrams = 0.25,
    saturatedFatGrams = 0.019,
    fibreGrams = 1.5,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.6),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.25, "Potassium (mg)" to 190.0),
    source = "USDA SR28 NDB 09236, https://fdc.nal.usda.gov/download-datasets/",
)
