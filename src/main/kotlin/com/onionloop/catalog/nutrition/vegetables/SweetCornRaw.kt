package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sweetCornRaw = Nutrition(
    name = "Sweet Corn, Raw",
    state = "Raw",
    foodState = "Corn, sweet, yellow, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 86.0,
    proteinGrams = 3.27,
    carbohydrateGrams = 18.7,
    sugarGrams = 6.26,
    fatGrams = 1.35,
    saturatedFatGrams = 0.325,
    fibreGrams = 2.0,
    sodiumMg = 15.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.8),
    minerals = mapOf("Calcium (mg)" to 2.0, "Iron (mg)" to 0.52, "Potassium (mg)" to 270.0),
    source = "USDA SR28 NDB 11167, https://fdc.nal.usda.gov/download-datasets/",
)
