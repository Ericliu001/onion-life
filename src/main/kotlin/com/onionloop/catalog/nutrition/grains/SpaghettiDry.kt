package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val spaghettiDry = Nutrition(
    name = "Spaghetti, Dry",
    state = "Dry",
    foodState = "Pasta, dry, enriched",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 371.0,
    proteinGrams = 13.04,
    carbohydrateGrams = 74.67,
    sugarGrams = 2.67,
    fatGrams = 1.51,
    saturatedFatGrams = 0.277,
    fibreGrams = 3.2,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 21.0, "Iron (mg)" to 3.3, "Potassium (mg)" to 223.0),
    source = "USDA SR28 NDB 20120, https://fdc.nal.usda.gov/download-datasets/",
)
