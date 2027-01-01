package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundClovesDry = Nutrition(
    name = "Ground Cloves, Dry",
    state = "Dry",
    foodState = "Spices, cloves, ground",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 274.0,
    proteinGrams = 5.97,
    carbohydrateGrams = 65.53,
    sugarGrams = 2.38,
    fatGrams = 13.0,
    saturatedFatGrams = 3.952,
    fibreGrams = 33.9,
    sodiumMg = 277.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.2),
    minerals = mapOf("Calcium (mg)" to 632.0, "Iron (mg)" to 11.83, "Potassium (mg)" to 1020.0),
    source = "USDA SR28 NDB 02011, https://fdc.nal.usda.gov/download-datasets/",
)
