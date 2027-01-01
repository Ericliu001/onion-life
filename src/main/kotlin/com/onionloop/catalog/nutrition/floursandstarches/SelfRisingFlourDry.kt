package com.onionloop.catalog.nutrition.floursandstarches

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val selfRisingFlourDry = Nutrition(
    name = "Self Rising Flour, Dry",
    state = "Dry",
    foodState = "Wheat flour, white, all-purpose, self-rising, enriched",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 354.0,
    proteinGrams = 9.89,
    carbohydrateGrams = 74.22,
    sugarGrams = 0.22,
    fatGrams = 0.97,
    saturatedFatGrams = 0.154,
    fibreGrams = 2.7,
    sodiumMg = 1193.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 338.0, "Iron (mg)" to 4.67, "Potassium (mg)" to 124.0),
    source = "USDA SR28 NDB 20082, https://fdc.nal.usda.gov/download-datasets/",
)
