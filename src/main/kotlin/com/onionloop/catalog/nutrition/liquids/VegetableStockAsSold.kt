package com.onionloop.catalog.nutrition.liquids

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val vegetableStockAsSold = Nutrition(
    name = "Vegetable Stock, As Sold",
    state = "As Sold",
    foodState = "Soup, vegetable broth, ready to serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 5.0,
    proteinGrams = 0.24,
    carbohydrateGrams = 0.93,
    sugarGrams = 0.55,
    fatGrams = 0.07,
    saturatedFatGrams = 0.028,
    fibreGrams = 0.0,
    sodiumMg = 296.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.4),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.06, "Potassium (mg)" to 19.0),
    source = "USDA SR28 NDB 06700, https://fdc.nal.usda.gov/download-datasets/",
)
