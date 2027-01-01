package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cantaloupeRaw = Nutrition(
    name = "Cantaloupe, Raw",
    state = "Raw",
    foodState = "Melons, cantaloupe, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 34.0,
    proteinGrams = 0.84,
    carbohydrateGrams = 8.16,
    sugarGrams = 7.86,
    fatGrams = 0.19,
    saturatedFatGrams = 0.051,
    fibreGrams = 0.9,
    sodiumMg = 16.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 36.7),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.21, "Potassium (mg)" to 267.0),
    source = "USDA SR28 NDB 09181, https://fdc.nal.usda.gov/download-datasets/",
)
