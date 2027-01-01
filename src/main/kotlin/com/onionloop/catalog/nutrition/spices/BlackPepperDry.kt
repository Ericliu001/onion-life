package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val blackPepperDry = Nutrition(
    name = "Black Pepper, Dry",
    state = "Dry",
    foodState = "Spices, pepper, black",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 251.0,
    proteinGrams = 10.39,
    carbohydrateGrams = 63.95,
    sugarGrams = 0.64,
    fatGrams = 3.26,
    saturatedFatGrams = 1.392,
    fibreGrams = 25.3,
    sodiumMg = 20.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 443.0, "Iron (mg)" to 9.71, "Potassium (mg)" to 1329.0),
    source = "USDA SR28 NDB 02030, https://fdc.nal.usda.gov/download-datasets/",
)
