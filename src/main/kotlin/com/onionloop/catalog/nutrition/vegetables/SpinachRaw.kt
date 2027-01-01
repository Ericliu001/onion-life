package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val spinachRaw = Nutrition(
    name = "Spinach, Raw",
    state = "Raw",
    foodState = "Spinach, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 23.0,
    proteinGrams = 2.86,
    carbohydrateGrams = 3.63,
    sugarGrams = 0.42,
    fatGrams = 0.39,
    saturatedFatGrams = 0.063,
    fibreGrams = 2.2,
    sodiumMg = 79.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 28.1),
    minerals = mapOf("Calcium (mg)" to 99.0, "Iron (mg)" to 2.71, "Potassium (mg)" to 558.0),
    source = "USDA SR28 NDB 11457, https://fdc.nal.usda.gov/download-datasets/",
)
