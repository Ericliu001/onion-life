package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val hoisinSauceAsSold = Nutrition(
    name = "Hoisin Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, hoisin, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 220.0,
    proteinGrams = 3.31,
    carbohydrateGrams = 44.08,
    sugarGrams = 27.26,
    fatGrams = 3.39,
    saturatedFatGrams = 0.568,
    fibreGrams = 2.8,
    sodiumMg = 1615.0,
    cholesterolMg = 3.0,
    vitamins = mapOf("C (mg)" to 0.4),
    minerals = mapOf("Calcium (mg)" to 32.0, "Iron (mg)" to 1.01, "Potassium (mg)" to 119.0),
    source = "USDA SR28 NDB 06175, https://fdc.nal.usda.gov/download-datasets/",
)
