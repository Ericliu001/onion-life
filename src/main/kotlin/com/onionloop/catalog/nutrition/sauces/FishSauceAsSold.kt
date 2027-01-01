package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val fishSauceAsSold = Nutrition(
    name = "Fish Sauce, As Sold",
    state = "As Sold",
    foodState = "Sauce, fish, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 35.0,
    proteinGrams = 5.06,
    carbohydrateGrams = 3.64,
    sugarGrams = 3.64,
    fatGrams = 0.01,
    saturatedFatGrams = 0.003,
    fibreGrams = 0.0,
    sodiumMg = 7851.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.5),
    minerals = mapOf("Calcium (mg)" to 43.0, "Iron (mg)" to 0.78, "Potassium (mg)" to 288.0),
    source = "USDA SR28 NDB 06179, https://fdc.nal.usda.gov/download-datasets/",
)
