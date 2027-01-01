package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val strawberryRaw = Nutrition(
    name = "Strawberry, Raw",
    state = "Raw",
    foodState = "Strawberries, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 32.0,
    proteinGrams = 0.67,
    carbohydrateGrams = 7.68,
    sugarGrams = 4.89,
    fatGrams = 0.3,
    saturatedFatGrams = 0.015,
    fibreGrams = 2.0,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 58.8),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.41, "Potassium (mg)" to 153.0),
    source = "USDA SR28 NDB 09316, https://fdc.nal.usda.gov/download-datasets/",
)
