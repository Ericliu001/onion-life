package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val salsaAsSold = Nutrition(
    name = "Salsa, As Sold",
    state = "As Sold",
    foodState = "Sauce, salsa, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 29.0,
    proteinGrams = 1.52,
    carbohydrateGrams = 6.64,
    sugarGrams = 4.01,
    fatGrams = 0.17,
    saturatedFatGrams = 0.021,
    fibreGrams = 1.9,
    sodiumMg = 711.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.9),
    minerals = mapOf("Calcium (mg)" to 30.0, "Iron (mg)" to 0.42, "Potassium (mg)" to 275.0),
    source = "USDA SR28 NDB 06164, https://fdc.nal.usda.gov/download-datasets/",
)
