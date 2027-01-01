package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val worcestershireSauceAsSold = Nutrition(
    name = "Worcestershire Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, worcestershire",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 78.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 19.46,
    sugarGrams = 10.03,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 980.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 13.0),
    minerals = mapOf("Calcium (mg)" to 107.0, "Iron (mg)" to 5.3, "Potassium (mg)" to 800.0),
    source = "USDA SR28 NDB 06971, https://fdc.nal.usda.gov/download-datasets/",
)
