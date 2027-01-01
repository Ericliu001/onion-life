package com.onionloop.catalog.nutrition.plantmilks

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val almondMilkAsSold = Nutrition(
    name = "Almond Milk, As Sold",
    state = "As Sold",
    foodState = "Beverages, almond milk, unsweetened, shelf stable",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 15.0,
    proteinGrams = 0.59,
    carbohydrateGrams = 0.58,
    sugarGrams = 0.0,
    fatGrams = 1.1,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 71.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 197.0, "Iron (mg)" to 0.35, "Potassium (mg)" to 67.0),
    source = "USDA SR28 NDB 14091, https://fdc.nal.usda.gov/download-datasets/",
)
