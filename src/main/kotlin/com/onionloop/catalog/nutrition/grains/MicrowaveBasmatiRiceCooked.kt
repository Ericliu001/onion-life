package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val microwaveBasmatiRiceCooked = Nutrition(
    name = "Microwave Basmati Rice, Cooked",
    state = "Cooked",
    foodState = "Rice, white, long-grain, regular, unenriched, cooked without salt",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 130.0,
    proteinGrams = 2.69,
    carbohydrateGrams = 28.17,
    sugarGrams = 0.05,
    fatGrams = 0.28,
    saturatedFatGrams = 0.077,
    fibreGrams = 0.4,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 10.0, "Iron (mg)" to 0.2, "Potassium (mg)" to 35.0),
    source = "USDA SR28 NDB 20445, https://fdc.nal.usda.gov/download-datasets/",
)
