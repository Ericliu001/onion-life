package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenMangoUnprepared = Nutrition(
    name = "Frozen Mango, Unprepared",
    state = "Unprepared",
    foodState = "Mangos, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 60.0,
    proteinGrams = 0.82,
    carbohydrateGrams = 14.98,
    sugarGrams = 13.66,
    fatGrams = 0.38,
    saturatedFatGrams = 0.092,
    fibreGrams = 1.6,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 36.4),
    minerals = mapOf("Calcium (mg)" to 11.0, "Iron (mg)" to 0.16, "Potassium (mg)" to 168.0),
    source = "USDA SR28 NDB 09176, https://fdc.nal.usda.gov/download-datasets/",
)
