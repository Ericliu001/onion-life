package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val teriyakiSauceAsSold = Nutrition(
    name = "Teriyaki Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, teriyaki, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 89.0,
    proteinGrams = 5.93,
    carbohydrateGrams = 15.56,
    sugarGrams = 14.1,
    fatGrams = 0.02,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.1,
    sodiumMg = 3833.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 1.7, "Potassium (mg)" to 225.0),
    source = "USDA SR28 NDB 06112, https://fdc.nal.usda.gov/download-datasets/",
)
