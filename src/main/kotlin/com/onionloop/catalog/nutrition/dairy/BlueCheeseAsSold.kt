package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val blueCheeseAsSold = Nutrition(
    name = "Blue Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, blue",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 353.0,
    proteinGrams = 21.4,
    carbohydrateGrams = 2.34,
    sugarGrams = 0.5,
    fatGrams = 28.74,
    saturatedFatGrams = 18.669,
    fibreGrams = 0.0,
    sodiumMg = 1146.0,
    cholesterolMg = 75.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 528.0, "Iron (mg)" to 0.31, "Potassium (mg)" to 256.0),
    source = "USDA SR28 NDB 01004, https://fdc.nal.usda.gov/download-datasets/",
)
