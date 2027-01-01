package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chickenThighRaw = Nutrition(
    name = "Chicken Thigh, Raw",
    state = "Raw",
    foodState = "Chicken, broilers or fryers, dark meat, thigh, meat only, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 121.0,
    proteinGrams = 19.66,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 4.12,
    saturatedFatGrams = 1.097,
    fibreGrams = 0.0,
    sodiumMg = 95.0,
    cholesterolMg = 94.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 7.0, "Iron (mg)" to 0.81, "Potassium (mg)" to 242.0),
    source = "USDA SR28 NDB 05096, https://fdc.nal.usda.gov/download-datasets/",
)
