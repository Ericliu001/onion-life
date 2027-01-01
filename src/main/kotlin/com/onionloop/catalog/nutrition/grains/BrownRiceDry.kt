package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val brownRiceDry = Nutrition(
    name = "Brown Rice, Dry",
    state = "Dry",
    foodState = "Rice, brown, long-grain, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 367.0,
    proteinGrams = 7.54,
    carbohydrateGrams = 76.25,
    sugarGrams = 0.66,
    fatGrams = 3.2,
    saturatedFatGrams = 0.591,
    fibreGrams = 3.6,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 1.29, "Potassium (mg)" to 250.0),
    source = "USDA SR28 NDB 20036, https://fdc.nal.usda.gov/download-datasets/",
)
