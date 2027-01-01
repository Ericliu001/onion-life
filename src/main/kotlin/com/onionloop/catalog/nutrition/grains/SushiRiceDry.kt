package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sushiRiceDry = Nutrition(
    name = "Sushi Rice, Dry",
    state = "Dry",
    foodState = "Rice, white, short-grain, enriched, uncooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 358.0,
    proteinGrams = 6.5,
    carbohydrateGrams = 79.15,
    sugarGrams = null,
    fatGrams = 0.52,
    saturatedFatGrams = 0.14,
    fibreGrams = 2.8,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 4.23, "Potassium (mg)" to 76.0),
    source = "USDA SR28 NDB 20052, https://fdc.nal.usda.gov/download-datasets/",
)
