package com.onionloop.catalog.nutrition.floursandstarches

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val allPurposeFlourDry = Nutrition(
    name = "All Purpose Flour, Dry",
    state = "Dry",
    foodState = "Wheat flour, white, all-purpose, enriched, bleached",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 364.0,
    proteinGrams = 10.33,
    carbohydrateGrams = 76.31,
    sugarGrams = 0.27,
    fatGrams = 0.98,
    saturatedFatGrams = 0.155,
    fibreGrams = 2.7,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 4.64, "Potassium (mg)" to 107.0),
    source = "USDA SR28 NDB 20081, https://fdc.nal.usda.gov/download-datasets/",
)
