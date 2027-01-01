package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sobaNoodlesDry = Nutrition(
    name = "Soba Noodles, Dry",
    state = "Dry",
    foodState = "Noodles, japanese, soba, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 336.0,
    proteinGrams = 14.38,
    carbohydrateGrams = 74.62,
    sugarGrams = null,
    fatGrams = 0.71,
    saturatedFatGrams = 0.136,
    fibreGrams = null,
    sodiumMg = 792.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 2.7, "Potassium (mg)" to 252.0),
    source = "USDA SR28 NDB 20114, https://fdc.nal.usda.gov/download-datasets/",
)
