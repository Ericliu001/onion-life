package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mustardAsSold = Nutrition(
    name = "Mustard, As Sold",
    state = "As Sold",
    foodState = "Mustard, prepared, yellow",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 60.0,
    proteinGrams = 3.74,
    carbohydrateGrams = 5.83,
    sugarGrams = 0.92,
    fatGrams = 3.34,
    saturatedFatGrams = 0.214,
    fibreGrams = 4.0,
    sodiumMg = 1104.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.3),
    minerals = mapOf("Calcium (mg)" to 63.0, "Iron (mg)" to 1.61, "Potassium (mg)" to 152.0),
    source = "USDA SR28 NDB 02046, https://fdc.nal.usda.gov/download-datasets/",
)
