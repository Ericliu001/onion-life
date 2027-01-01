package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundTurkeyRaw = Nutrition(
    name = "Ground Turkey, Raw",
    state = "Raw",
    foodState = "Ground turkey, fat free, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 112.0,
    proteinGrams = 23.57,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 1.95,
    saturatedFatGrams = 0.487,
    fibreGrams = 0.0,
    sodiumMg = 51.0,
    cholesterolMg = 55.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.77, "Potassium (mg)" to 295.0),
    source = "USDA SR28 NDB 05662, https://fdc.nal.usda.gov/download-datasets/",
)
