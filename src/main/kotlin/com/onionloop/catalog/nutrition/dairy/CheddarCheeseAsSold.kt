package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cheddarCheeseAsSold = Nutrition(
    name = "Cheddar Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, cheddar",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 404.0,
    proteinGrams = 22.87,
    carbohydrateGrams = 3.09,
    sugarGrams = 0.48,
    fatGrams = 33.31,
    saturatedFatGrams = 18.867,
    fibreGrams = 0.0,
    sodiumMg = 653.0,
    cholesterolMg = 99.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 710.0, "Iron (mg)" to 0.14, "Potassium (mg)" to 76.0),
    source = "USDA SR28 NDB 01009, https://fdc.nal.usda.gov/download-datasets/",
)
