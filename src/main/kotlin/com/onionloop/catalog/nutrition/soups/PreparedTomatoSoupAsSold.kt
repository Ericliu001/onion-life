package com.onionloop.catalog.nutrition.soups

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val preparedTomatoSoupAsSold = Nutrition(
    name = "Prepared Tomato Soup, As Sold",
    state = "As Sold",
    foodState = "Soup, tomato, low sodium, with water",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 30.0,
    proteinGrams = 0.79,
    carbohydrateGrams = 6.57,
    sugarGrams = 3.97,
    fatGrams = 0.28,
    saturatedFatGrams = 0.076,
    fibreGrams = 0.6,
    sodiumMg = 33.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.3),
    minerals = mapOf("Calcium (mg)" to 8.0, "Iron (mg)" to 0.54, "Potassium (mg)" to 112.0),
    source = "USDA SR28 NDB 06964, https://fdc.nal.usda.gov/download-datasets/",
)
