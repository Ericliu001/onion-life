package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tomatoPastaSauceAsSold = Nutrition(
    name = "Tomato Pasta Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, pasta, spaghetti/marinara, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 50.0,
    proteinGrams = 1.39,
    carbohydrateGrams = 7.43,
    sugarGrams = 4.91,
    fatGrams = 1.61,
    saturatedFatGrams = 0.218,
    fibreGrams = 1.8,
    sodiumMg = 437.0,
    cholesterolMg = 2.0,
    vitamins = mapOf("C (mg)" to 2.0),
    minerals = mapOf("Calcium (mg)" to 26.0, "Iron (mg)" to 0.73, "Potassium (mg)" to 320.0),
    source = "USDA SR28 NDB 06931, https://fdc.nal.usda.gov/download-datasets/",
)
