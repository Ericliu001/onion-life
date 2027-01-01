package com.onionloop.catalog.nutrition.soups

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val preparedVegetableSoupAsSold = Nutrition(
    name = "Prepared Vegetable Soup, As Sold",
    state = "As Sold",
    foodState = "Soup, chunky vegetable, canned, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 39.0,
    proteinGrams = 1.14,
    carbohydrateGrams = 7.9,
    sugarGrams = 1.56,
    fatGrams = 0.36,
    saturatedFatGrams = 0.045,
    fibreGrams = 1.1,
    sodiumMg = 267.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.7),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 0.51, "Potassium (mg)" to 180.0),
    source = "USDA SR28 NDB 06067, https://fdc.nal.usda.gov/download-datasets/",
)
