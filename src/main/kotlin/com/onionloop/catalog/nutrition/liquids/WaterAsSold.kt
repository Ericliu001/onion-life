package com.onionloop.catalog.nutrition.liquids

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val waterAsSold = Nutrition(
    name = "Water, As Sold",
    state = "As Sold",
    foodState = "Beverages, water, tap, drinking",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 0.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.0, "Potassium (mg)" to 0.0),
    source = "USDA SR28 NDB 14411, https://fdc.nal.usda.gov/download-datasets/",
)
