package com.onionloop.catalog.nutrition.floursandstarches

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cornstarchDry = Nutrition(
    name = "Cornstarch, Dry",
    state = "Dry",
    foodState = "Cornstarch",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 381.0,
    proteinGrams = 0.26,
    carbohydrateGrams = 91.27,
    sugarGrams = 0.0,
    fatGrams = 0.05,
    saturatedFatGrams = 0.009,
    fibreGrams = 0.9,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 2.0, "Iron (mg)" to 0.47, "Potassium (mg)" to 3.0),
    source = "USDA SR28 NDB 20027, https://fdc.nal.usda.gov/download-datasets/",
)
