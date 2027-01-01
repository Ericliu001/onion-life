package com.onionloop.catalog.nutrition.seasonings

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val saltAsSold = Nutrition(
    name = "Salt, As Sold",
    state = "As Sold",
    foodState = "Salt, table",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 0.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 38758.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 24.0, "Iron (mg)" to 0.33, "Potassium (mg)" to 8.0),
    source = "USDA SR28 NDB 02047, https://fdc.nal.usda.gov/download-datasets/",
)
