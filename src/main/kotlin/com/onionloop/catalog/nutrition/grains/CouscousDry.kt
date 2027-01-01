package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val couscousDry = Nutrition(
    name = "Couscous, Dry",
    state = "Dry",
    foodState = "Couscous, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 376.0,
    proteinGrams = 12.76,
    carbohydrateGrams = 77.43,
    sugarGrams = null,
    fatGrams = 0.64,
    saturatedFatGrams = 0.117,
    fibreGrams = 5.0,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 24.0, "Iron (mg)" to 1.08, "Potassium (mg)" to 166.0),
    source = "USDA SR28 NDB 20028, https://fdc.nal.usda.gov/download-datasets/",
)
