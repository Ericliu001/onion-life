package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundGingerDry = Nutrition(
    name = "Ground Ginger, Dry",
    state = "Dry",
    foodState = "Spices, ginger, ground",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 335.0,
    proteinGrams = 8.98,
    carbohydrateGrams = 71.62,
    sugarGrams = 3.39,
    fatGrams = 4.24,
    saturatedFatGrams = 2.599,
    fibreGrams = 14.1,
    sodiumMg = 27.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.7),
    minerals = mapOf("Calcium (mg)" to 114.0, "Iron (mg)" to 19.8, "Potassium (mg)" to 1320.0),
    source = "USDA SR28 NDB 02021, https://fdc.nal.usda.gov/download-datasets/",
)
