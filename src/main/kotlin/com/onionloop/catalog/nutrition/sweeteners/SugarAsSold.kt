package com.onionloop.catalog.nutrition.sweeteners

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sugarAsSold = Nutrition(
    name = "Sugar, As Sold",
    state = "As Sold",
    foodState = "Sugars, granulated",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 387.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 99.98,
    sugarGrams = 99.8,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 1.0, "Iron (mg)" to 0.05, "Potassium (mg)" to 2.0),
    source = "USDA SR28 NDB 19335, https://fdc.nal.usda.gov/download-datasets/",
)
