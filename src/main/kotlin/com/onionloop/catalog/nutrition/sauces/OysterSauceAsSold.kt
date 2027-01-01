package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val oysterSauceAsSold = Nutrition(
    name = "Oyster Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, oyster, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 51.0,
    proteinGrams = 1.35,
    carbohydrateGrams = 10.92,
    sugarGrams = 0.0,
    fatGrams = 0.25,
    saturatedFatGrams = 0.043,
    fibreGrams = 0.3,
    sodiumMg = 2733.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.1),
    minerals = mapOf("Calcium (mg)" to 32.0, "Iron (mg)" to 0.18, "Potassium (mg)" to 54.0),
    source = "USDA SR28 NDB 06176, https://fdc.nal.usda.gov/download-datasets/",
)
