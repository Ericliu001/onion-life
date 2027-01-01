package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundNutmegDry = Nutrition(
    name = "Ground Nutmeg, Dry",
    state = "Dry",
    foodState = "Spices, nutmeg, ground",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 525.0,
    proteinGrams = 5.84,
    carbohydrateGrams = 49.29,
    sugarGrams = 2.99,
    fatGrams = 36.31,
    saturatedFatGrams = 25.94,
    fibreGrams = 20.8,
    sodiumMg = 16.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.0),
    minerals = mapOf("Calcium (mg)" to 184.0, "Iron (mg)" to 3.04, "Potassium (mg)" to 350.0),
    source = "USDA SR28 NDB 02025, https://fdc.nal.usda.gov/download-datasets/",
)
