package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val shallotRaw = Nutrition(
    name = "Shallot, Raw",
    state = "Raw",
    foodState = "Shallots, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 72.0,
    proteinGrams = 2.5,
    carbohydrateGrams = 16.8,
    sugarGrams = 7.87,
    fatGrams = 0.1,
    saturatedFatGrams = 0.017,
    fibreGrams = 3.2,
    sodiumMg = 12.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 8.0),
    minerals = mapOf("Calcium (mg)" to 37.0, "Iron (mg)" to 1.2, "Potassium (mg)" to 334.0),
    source = "USDA SR28 NDB 11677, https://fdc.nal.usda.gov/download-datasets/",
)
