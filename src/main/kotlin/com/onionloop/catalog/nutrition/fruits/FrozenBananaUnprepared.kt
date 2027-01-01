package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBananaUnprepared = Nutrition(
    name = "Frozen Banana, Unprepared",
    state = "Unprepared",
    foodState = "Bananas, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 89.0,
    proteinGrams = 1.09,
    carbohydrateGrams = 22.84,
    sugarGrams = 12.23,
    fatGrams = 0.33,
    saturatedFatGrams = 0.112,
    fibreGrams = 2.6,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 8.7),
    minerals = mapOf("Calcium (mg)" to 5.0, "Iron (mg)" to 0.26, "Potassium (mg)" to 358.0),
    source = "USDA SR28 NDB 09040, https://fdc.nal.usda.gov/download-datasets/",
)
