package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val creamAsSold = Nutrition(
    name = "Cream, As Sold",
    state = "As Sold",
    foodState = "Cream, fluid, heavy whipping",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 340.0,
    proteinGrams = 2.84,
    carbohydrateGrams = 2.74,
    sugarGrams = 2.92,
    fatGrams = 36.08,
    saturatedFatGrams = 23.032,
    fibreGrams = 0.0,
    sodiumMg = 27.0,
    cholesterolMg = 113.0,
    vitamins = mapOf("C (mg)" to 0.6),
    minerals = mapOf("Calcium (mg)" to 66.0, "Iron (mg)" to 0.1, "Potassium (mg)" to 95.0),
    source = "USDA SR28 NDB 01053, https://fdc.nal.usda.gov/download-datasets/",
)
