package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pitaBreadAsSold = Nutrition(
    name = "Pita Bread, As Sold",
    state = "As Sold",
    foodState = "Bread, pita, white, unenriched",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 275.0,
    proteinGrams = 9.1,
    carbohydrateGrams = 55.7,
    sugarGrams = null,
    fatGrams = 1.2,
    saturatedFatGrams = 0.166,
    fibreGrams = 2.2,
    sodiumMg = 536.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 86.0, "Iron (mg)" to 1.4, "Potassium (mg)" to 120.0),
    source = "USDA SR28 NDB 18413, https://fdc.nal.usda.gov/download-datasets/",
)
