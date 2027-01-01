package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val driedThymeDry = Nutrition(
    name = "Dried Thyme, Dry",
    state = "Dry",
    foodState = "Spices, thyme, dried",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 276.0,
    proteinGrams = 9.11,
    carbohydrateGrams = 63.94,
    sugarGrams = 1.71,
    fatGrams = 7.43,
    saturatedFatGrams = 2.73,
    fibreGrams = 37.0,
    sodiumMg = 55.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 50.0),
    minerals = mapOf("Calcium (mg)" to 1890.0, "Iron (mg)" to 123.6, "Potassium (mg)" to 814.0),
    source = "USDA SR28 NDB 02042, https://fdc.nal.usda.gov/download-datasets/",
)
