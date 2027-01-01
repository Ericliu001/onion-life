package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val babyCarrotsRaw = Nutrition(
    name = "Baby Carrots, Raw",
    state = "Raw",
    foodState = "Carrots, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 41.0,
    proteinGrams = 0.93,
    carbohydrateGrams = 9.58,
    sugarGrams = 4.74,
    fatGrams = 0.24,
    saturatedFatGrams = 0.037,
    fibreGrams = 2.8,
    sodiumMg = 69.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.9),
    minerals = mapOf("Calcium (mg)" to 33.0, "Iron (mg)" to 0.3, "Potassium (mg)" to 320.0),
    source = "USDA SR28 NDB 11124, https://fdc.nal.usda.gov/download-datasets/",
)
