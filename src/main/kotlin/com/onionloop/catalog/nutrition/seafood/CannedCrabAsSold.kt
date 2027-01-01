package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedCrabAsSold = Nutrition(
    name = "Canned Crab, As Sold",
    state = "As Sold",
    foodState = "Crustaceans, crab, blue, canned",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 83.0,
    proteinGrams = 17.88,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 0.74,
    saturatedFatGrams = 0.201,
    fibreGrams = 0.0,
    sodiumMg = 563.0,
    cholesterolMg = 97.0,
    vitamins = mapOf("C (mg)" to 3.3),
    minerals = mapOf("Calcium (mg)" to 91.0, "Iron (mg)" to 0.5, "Potassium (mg)" to 259.0),
    source = "USDA SR28 NDB 15141, https://fdc.nal.usda.gov/download-datasets/",
)
