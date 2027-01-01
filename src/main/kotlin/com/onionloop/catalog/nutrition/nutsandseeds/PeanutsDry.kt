package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val peanutsDry = Nutrition(
    name = "Peanuts, Dry",
    state = "Dry",
    foodState = "Peanuts, all types, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 567.0,
    proteinGrams = 25.8,
    carbohydrateGrams = 16.13,
    sugarGrams = 4.72,
    fatGrams = 49.24,
    saturatedFatGrams = 6.279,
    fibreGrams = 8.5,
    sodiumMg = 18.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 92.0, "Iron (mg)" to 4.58, "Potassium (mg)" to 705.0),
    source = "USDA SR28 NDB 16087, https://fdc.nal.usda.gov/download-datasets/",
)
