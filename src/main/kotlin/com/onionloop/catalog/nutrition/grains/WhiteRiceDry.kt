package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val whiteRiceDry = Nutrition(
    name = "White Rice, Dry",
    state = "Dry",
    foodState = "Rice, white, long-grain, regular, raw, unenriched",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 365.0,
    proteinGrams = 7.13,
    carbohydrateGrams = 79.95,
    sugarGrams = 0.12,
    fatGrams = 0.66,
    saturatedFatGrams = 0.18,
    fibreGrams = 1.3,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 28.0, "Iron (mg)" to 0.8, "Potassium (mg)" to 115.0),
    source = "USDA SR28 NDB 20444, https://fdc.nal.usda.gov/download-datasets/",
)
