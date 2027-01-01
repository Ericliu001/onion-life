package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val milletDry = Nutrition(
    name = "Millet, Dry",
    state = "Dry",
    foodState = "Millet, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 378.0,
    proteinGrams = 11.02,
    carbohydrateGrams = 72.85,
    sugarGrams = null,
    fatGrams = 4.22,
    saturatedFatGrams = 0.723,
    fibreGrams = 8.5,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 8.0, "Iron (mg)" to 3.01, "Potassium (mg)" to 195.0),
    source = "USDA SR28 NDB 20031, https://fdc.nal.usda.gov/download-datasets/",
)
