package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val rolledOatsDry = Nutrition(
    name = "Rolled Oats, Dry",
    state = "Dry",
    foodState = "Cereals, oats, regular and quick, not fortified, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 379.0,
    proteinGrams = 13.15,
    carbohydrateGrams = 67.7,
    sugarGrams = 0.99,
    fatGrams = 6.52,
    saturatedFatGrams = 1.11,
    fibreGrams = 10.1,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 52.0, "Iron (mg)" to 4.25, "Potassium (mg)" to 362.0),
    source = "USDA SR28 NDB 08120, https://fdc.nal.usda.gov/download-datasets/",
)
