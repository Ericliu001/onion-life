package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pumpkinRaw = Nutrition(
    name = "Pumpkin, Raw",
    state = "Raw",
    foodState = "Pumpkin, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 26.0,
    proteinGrams = 1.0,
    carbohydrateGrams = 6.5,
    sugarGrams = 2.76,
    fatGrams = 0.1,
    saturatedFatGrams = 0.052,
    fibreGrams = 0.5,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 9.0),
    minerals = mapOf("Calcium (mg)" to 21.0, "Iron (mg)" to 0.8, "Potassium (mg)" to 340.0),
    source = "USDA SR28 NDB 11422, https://fdc.nal.usda.gov/download-datasets/",
)
