package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundCorianderDry = Nutrition(
    name = "Ground Coriander, Dry",
    state = "Dry",
    foodState = "Spices, coriander seed",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 298.0,
    proteinGrams = 12.37,
    carbohydrateGrams = 54.99,
    sugarGrams = null,
    fatGrams = 17.77,
    saturatedFatGrams = 0.99,
    fibreGrams = 41.9,
    sodiumMg = 35.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 21.0),
    minerals = mapOf("Calcium (mg)" to 709.0, "Iron (mg)" to 16.32, "Potassium (mg)" to 1267.0),
    source = "USDA SR28 NDB 02013, https://fdc.nal.usda.gov/download-datasets/",
)
