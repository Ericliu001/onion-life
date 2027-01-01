package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val onionRaw = Nutrition(
    name = "Onion, Raw",
    state = "Raw",
    foodState = "Onions, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 40.0,
    proteinGrams = 1.1,
    carbohydrateGrams = 9.34,
    sugarGrams = 4.24,
    fatGrams = 0.1,
    saturatedFatGrams = 0.042,
    fibreGrams = 1.7,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 7.4),
    minerals = mapOf("Calcium (mg)" to 23.0, "Iron (mg)" to 0.21, "Potassium (mg)" to 146.0),
    source = "USDA SR28 NDB 11282, https://fdc.nal.usda.gov/download-datasets/",
)
