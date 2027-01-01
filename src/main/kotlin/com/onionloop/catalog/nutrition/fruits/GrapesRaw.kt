package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val grapesRaw = Nutrition(
    name = "Grapes, Raw",
    state = "Raw",
    foodState = "Grapes, red or green (European type, such as Thompson seedless), raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 69.0,
    proteinGrams = 0.72,
    carbohydrateGrams = 18.1,
    sugarGrams = 15.48,
    fatGrams = 0.16,
    saturatedFatGrams = 0.054,
    fibreGrams = 0.9,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.2),
    minerals = mapOf("Calcium (mg)" to 10.0, "Iron (mg)" to 0.36, "Potassium (mg)" to 191.0),
    source = "USDA SR28 NDB 09132, https://fdc.nal.usda.gov/download-datasets/",
)
