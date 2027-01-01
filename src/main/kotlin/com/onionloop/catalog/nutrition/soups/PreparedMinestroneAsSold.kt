package com.onionloop.catalog.nutrition.soups

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val preparedMinestroneAsSold = Nutrition(
    name = "Prepared Minestrone, As Sold",
    state = "As Sold",
    foodState = "Soup, minestrone, canned, chunky, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 53.0,
    proteinGrams = 2.13,
    carbohydrateGrams = 8.64,
    sugarGrams = 2.17,
    fatGrams = 1.17,
    saturatedFatGrams = 0.62,
    fibreGrams = 2.4,
    sodiumMg = 288.0,
    cholesterolMg = 2.0,
    vitamins = mapOf("C (mg)" to 2.0),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.74, "Potassium (mg)" to 255.0),
    source = "USDA SR28 NDB 06039, https://fdc.nal.usda.gov/download-datasets/",
)
