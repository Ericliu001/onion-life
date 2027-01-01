package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val fetaCheeseAsSold = Nutrition(
    name = "Feta Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, feta",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 264.0,
    proteinGrams = 14.21,
    carbohydrateGrams = 4.09,
    sugarGrams = 4.09,
    fatGrams = 21.28,
    saturatedFatGrams = 14.946,
    fibreGrams = 0.0,
    sodiumMg = 917.0,
    cholesterolMg = 89.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 493.0, "Iron (mg)" to 0.65, "Potassium (mg)" to 62.0),
    source = "USDA SR28 NDB 01019, https://fdc.nal.usda.gov/download-datasets/",
)
