package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pestoAsSold = Nutrition(
    name = "Pesto, As Sold",
    state = "As Sold",
    foodState = "Sauce, pesto, ready-to-serve, shelf stable",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 426.0,
    proteinGrams = 5.0,
    carbohydrateGrams = 6.14,
    sugarGrams = 1.92,
    fatGrams = 42.42,
    saturatedFatGrams = 7.362,
    fibreGrams = 1.7,
    sodiumMg = 998.0,
    cholesterolMg = null,
    vitamins = mapOf("C (mg)" to 0.1),
    minerals = mapOf("Calcium (mg)" to 173.0, "Iron (mg)" to 0.88, "Potassium (mg)" to 205.0),
    source = "USDA SR28 NDB 06627, https://fdc.nal.usda.gov/download-datasets/",
)
