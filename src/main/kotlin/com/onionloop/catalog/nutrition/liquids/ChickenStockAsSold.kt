package com.onionloop.catalog.nutrition.liquids

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chickenStockAsSold = Nutrition(
    name = "Chicken Stock, As Sold",
    state = "As Sold",
    foodState = "Soup, stock, chicken, home-prepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 36.0,
    proteinGrams = 2.52,
    carbohydrateGrams = 3.53,
    sugarGrams = 1.58,
    fatGrams = 1.2,
    saturatedFatGrams = 0.321,
    fibreGrams = 0.0,
    sodiumMg = 143.0,
    cholesterolMg = 3.0,
    vitamins = mapOf("C (mg)" to 0.2),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.21, "Potassium (mg)" to 105.0),
    source = "USDA SR28 NDB 06172, https://fdc.nal.usda.gov/download-datasets/",
)
