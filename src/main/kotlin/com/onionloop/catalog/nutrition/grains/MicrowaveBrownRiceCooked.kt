package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val microwaveBrownRiceCooked = Nutrition(
    name = "Microwave Brown Rice, Cooked",
    state = "Cooked",
    foodState = "Rice, brown, long-grain, cooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 123.0,
    proteinGrams = 2.74,
    carbohydrateGrams = 25.58,
    sugarGrams = 0.24,
    fatGrams = 0.97,
    saturatedFatGrams = 0.26,
    fibreGrams = 1.6,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.56, "Potassium (mg)" to 86.0),
    source = "USDA SR28 NDB 20037, https://fdc.nal.usda.gov/download-datasets/",
)
