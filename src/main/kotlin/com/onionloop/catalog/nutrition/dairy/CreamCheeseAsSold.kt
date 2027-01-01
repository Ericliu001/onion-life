package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val creamCheeseAsSold = Nutrition(
    name = "Cream Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, cream",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 350.0,
    proteinGrams = 6.15,
    carbohydrateGrams = 5.52,
    sugarGrams = 3.76,
    fatGrams = 34.44,
    saturatedFatGrams = 20.213,
    fibreGrams = 0.0,
    sodiumMg = 314.0,
    cholesterolMg = 101.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 97.0, "Iron (mg)" to 0.11, "Potassium (mg)" to 132.0),
    source = "USDA SR28 NDB 01017, https://fdc.nal.usda.gov/download-datasets/",
)
