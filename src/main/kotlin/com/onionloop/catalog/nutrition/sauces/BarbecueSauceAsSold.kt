package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val barbecueSauceAsSold = Nutrition(
    name = "Barbecue Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, barbecue",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 172.0,
    proteinGrams = 0.82,
    carbohydrateGrams = 40.77,
    sugarGrams = 33.24,
    fatGrams = 0.63,
    saturatedFatGrams = 0.045,
    fibreGrams = 0.9,
    sodiumMg = 1027.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.6),
    minerals = mapOf("Calcium (mg)" to 33.0, "Iron (mg)" to 0.64, "Potassium (mg)" to 232.0),
    source = "USDA SR28 NDB 06150, https://fdc.nal.usda.gov/download-datasets/",
)
