package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val swissChardRaw = Nutrition(
    name = "Swiss Chard, Raw",
    state = "Raw",
    foodState = "Chard, swiss, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 19.0,
    proteinGrams = 1.8,
    carbohydrateGrams = 3.74,
    sugarGrams = 1.1,
    fatGrams = 0.2,
    saturatedFatGrams = 0.03,
    fibreGrams = 1.6,
    sodiumMg = 213.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 30.0),
    minerals = mapOf("Calcium (mg)" to 51.0, "Iron (mg)" to 1.8, "Potassium (mg)" to 379.0),
    source = "USDA SR28 NDB 11147, https://fdc.nal.usda.gov/download-datasets/",
)
