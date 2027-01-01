package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundTurmericDry = Nutrition(
    name = "Ground Turmeric, Dry",
    state = "Dry",
    foodState = "Spices, turmeric, ground",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 312.0,
    proteinGrams = 9.68,
    carbohydrateGrams = 67.14,
    sugarGrams = 3.21,
    fatGrams = 3.25,
    saturatedFatGrams = 1.838,
    fibreGrams = 22.7,
    sodiumMg = 27.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.7),
    minerals = mapOf("Calcium (mg)" to 168.0, "Iron (mg)" to 55.0, "Potassium (mg)" to 2080.0),
    source = "USDA SR28 NDB 02043, https://fdc.nal.usda.gov/download-datasets/",
)
