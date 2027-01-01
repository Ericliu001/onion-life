package com.onionloop.catalog.nutrition.soups

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val preparedMushroomSoupAsSold = Nutrition(
    name = "Prepared Mushroom Soup, As Sold",
    state = "As Sold",
    foodState = "Soup, cream of mushroom, low sodium, ready-to-serve, canned",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 53.0,
    proteinGrams = 1.0,
    carbohydrateGrams = 4.53,
    sugarGrams = 1.72,
    fatGrams = 3.7,
    saturatedFatGrams = 1.005,
    fibreGrams = 0.2,
    sodiumMg = 20.0,
    cholesterolMg = 1.0,
    vitamins = mapOf("C (mg)" to 0.4),
    minerals = mapOf("Calcium (mg)" to 19.0, "Iron (mg)" to 0.21, "Potassium (mg)" to 41.0),
    source = "USDA SR28 NDB 06968, https://fdc.nal.usda.gov/download-datasets/",
)
