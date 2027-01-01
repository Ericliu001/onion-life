package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val colbyCheeseAsSold = Nutrition(
    name = "Colby Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, colby",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 394.0,
    proteinGrams = 23.76,
    carbohydrateGrams = 2.57,
    sugarGrams = 0.52,
    fatGrams = 32.11,
    saturatedFatGrams = 20.218,
    fibreGrams = 0.0,
    sodiumMg = 604.0,
    cholesterolMg = 95.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 685.0, "Iron (mg)" to 0.76, "Potassium (mg)" to 127.0),
    source = "USDA SR28 NDB 01011, https://fdc.nal.usda.gov/download-datasets/",
)
