package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val milkAsSold = Nutrition(
    name = "Milk, As Sold",
    state = "As Sold",
    foodState = "Milk, whole, 3.25% milkfat, with added vitamin D",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 61.0,
    proteinGrams = 3.15,
    carbohydrateGrams = 4.8,
    sugarGrams = 5.05,
    fatGrams = 3.25,
    saturatedFatGrams = 1.865,
    fibreGrams = 0.0,
    sodiumMg = 43.0,
    cholesterolMg = 10.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 113.0, "Iron (mg)" to 0.03, "Potassium (mg)" to 132.0),
    source = "USDA SR28 NDB 01077, https://fdc.nal.usda.gov/download-datasets/",
)
