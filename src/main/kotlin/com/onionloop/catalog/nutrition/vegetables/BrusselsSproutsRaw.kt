package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val brusselsSproutsRaw = Nutrition(
    name = "Brussels Sprouts, Raw",
    state = "Raw",
    foodState = "Brussels sprouts, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 43.0,
    proteinGrams = 3.38,
    carbohydrateGrams = 8.95,
    sugarGrams = 2.2,
    fatGrams = 0.3,
    saturatedFatGrams = 0.062,
    fibreGrams = 3.8,
    sodiumMg = 25.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 85.0),
    minerals = mapOf("Calcium (mg)" to 42.0, "Iron (mg)" to 1.4, "Potassium (mg)" to 389.0),
    source = "USDA SR28 NDB 11098, https://fdc.nal.usda.gov/download-datasets/",
)
