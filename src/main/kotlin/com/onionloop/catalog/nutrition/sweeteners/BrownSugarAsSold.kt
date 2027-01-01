package com.onionloop.catalog.nutrition.sweeteners

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val brownSugarAsSold = Nutrition(
    name = "Brown Sugar, As Sold",
    state = "As Sold",
    foodState = "Sugars, brown",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 380.0,
    proteinGrams = 0.12,
    carbohydrateGrams = 98.09,
    sugarGrams = 97.02,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 28.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 83.0, "Iron (mg)" to 0.71, "Potassium (mg)" to 133.0),
    source = "USDA SR28 NDB 19334, https://fdc.nal.usda.gov/download-datasets/",
)
