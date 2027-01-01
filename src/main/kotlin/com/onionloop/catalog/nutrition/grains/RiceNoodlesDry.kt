package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val riceNoodlesDry = Nutrition(
    name = "Rice Noodles, Dry",
    state = "Dry",
    foodState = "Rice noodles, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 364.0,
    proteinGrams = 5.95,
    carbohydrateGrams = 80.18,
    sugarGrams = 0.12,
    fatGrams = 0.56,
    saturatedFatGrams = 0.153,
    fibreGrams = 1.6,
    sodiumMg = 182.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 0.7, "Potassium (mg)" to 30.0),
    source = "USDA SR28 NDB 20133, https://fdc.nal.usda.gov/download-datasets/",
)
