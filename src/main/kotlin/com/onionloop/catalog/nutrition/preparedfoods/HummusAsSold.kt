package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val hummusAsSold = Nutrition(
    name = "Hummus, As Sold",
    state = "As Sold",
    foodState = "Hummus, commercial",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 166.0,
    proteinGrams = 7.9,
    carbohydrateGrams = 14.29,
    sugarGrams = null,
    fatGrams = 9.6,
    saturatedFatGrams = 1.437,
    fibreGrams = 6.0,
    sodiumMg = 379.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 38.0, "Iron (mg)" to 2.44, "Potassium (mg)" to 228.0),
    source = "USDA SR28 NDB 16158, https://fdc.nal.usda.gov/download-datasets/",
)
