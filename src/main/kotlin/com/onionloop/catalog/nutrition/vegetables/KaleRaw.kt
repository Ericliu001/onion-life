package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val kaleRaw = Nutrition(
    name = "Kale, Raw",
    state = "Raw",
    foodState = "Kale, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 49.0,
    proteinGrams = 4.28,
    carbohydrateGrams = 8.75,
    sugarGrams = 2.26,
    fatGrams = 0.93,
    saturatedFatGrams = 0.091,
    fibreGrams = 3.6,
    sodiumMg = 38.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 120.0),
    minerals = mapOf("Calcium (mg)" to 150.0, "Iron (mg)" to 1.47, "Potassium (mg)" to 491.0),
    source = "USDA SR28 NDB 11233, https://fdc.nal.usda.gov/download-datasets/",
)
