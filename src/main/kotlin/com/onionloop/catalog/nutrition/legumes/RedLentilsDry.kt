package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val redLentilsDry = Nutrition(
    name = "Red Lentils, Dry",
    state = "Dry",
    foodState = "Lentils, pink or red, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 358.0,
    proteinGrams = 23.91,
    carbohydrateGrams = 63.1,
    sugarGrams = null,
    fatGrams = 2.17,
    saturatedFatGrams = 0.379,
    fibreGrams = 10.8,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.7),
    minerals = mapOf("Calcium (mg)" to 48.0, "Iron (mg)" to 7.39, "Potassium (mg)" to 668.0),
    source = "USDA SR28 NDB 16144, https://fdc.nal.usda.gov/download-datasets/",
)
