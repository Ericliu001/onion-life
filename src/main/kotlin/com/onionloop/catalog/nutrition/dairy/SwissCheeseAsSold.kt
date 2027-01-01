package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val swissCheeseAsSold = Nutrition(
    name = "Swiss Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, swiss",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 393.0,
    proteinGrams = 26.96,
    carbohydrateGrams = 1.44,
    sugarGrams = 0.0,
    fatGrams = 30.99,
    saturatedFatGrams = 18.227,
    fibreGrams = 0.0,
    sodiumMg = 187.0,
    cholesterolMg = 93.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 890.0, "Iron (mg)" to 0.13, "Potassium (mg)" to 72.0),
    source = "USDA SR28 NDB 01040, https://fdc.nal.usda.gov/download-datasets/",
)
