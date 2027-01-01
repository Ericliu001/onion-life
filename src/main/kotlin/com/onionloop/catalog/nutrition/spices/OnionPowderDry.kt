package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val onionPowderDry = Nutrition(
    name = "Onion Powder, Dry",
    state = "Dry",
    foodState = "Spices, onion powder",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 341.0,
    proteinGrams = 10.41,
    carbohydrateGrams = 79.12,
    sugarGrams = 6.63,
    fatGrams = 1.04,
    saturatedFatGrams = 0.219,
    fibreGrams = 15.2,
    sodiumMg = 73.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 23.4),
    minerals = mapOf("Calcium (mg)" to 384.0, "Iron (mg)" to 3.9, "Potassium (mg)" to 985.0),
    source = "USDA SR28 NDB 02026, https://fdc.nal.usda.gov/download-datasets/",
)
