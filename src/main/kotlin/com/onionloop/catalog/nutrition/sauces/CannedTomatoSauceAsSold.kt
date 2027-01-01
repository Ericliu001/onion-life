package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedTomatoSauceAsSold = Nutrition(
    name = "Canned Tomato Sauce, As Sold",
    state = "As Sold",
    foodState = "Tomato products, canned, sauce",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 24.0,
    proteinGrams = 1.2,
    carbohydrateGrams = 5.31,
    sugarGrams = 3.56,
    fatGrams = 0.3,
    saturatedFatGrams = 0.041,
    fibreGrams = 1.5,
    sodiumMg = 474.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 7.0),
    minerals = mapOf("Calcium (mg)" to 14.0, "Iron (mg)" to 0.96, "Potassium (mg)" to 297.0),
    source = "USDA SR28 NDB 11549, https://fdc.nal.usda.gov/download-datasets/",
)
