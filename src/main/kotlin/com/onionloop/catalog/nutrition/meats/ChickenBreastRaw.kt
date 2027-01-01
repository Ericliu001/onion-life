package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chickenBreastRaw = Nutrition(
    name = "Chicken Breast, Raw",
    state = "Raw",
    foodState = "Chicken, broiler or fryers, breast, skinless, boneless, meat only, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 120.0,
    proteinGrams = 22.5,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 2.62,
    saturatedFatGrams = 0.563,
    fibreGrams = 0.0,
    sodiumMg = 45.0,
    cholesterolMg = 73.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 5.0, "Iron (mg)" to 0.37, "Potassium (mg)" to 334.0),
    source = "USDA SR28 NDB 05062, https://fdc.nal.usda.gov/download-datasets/",
)
