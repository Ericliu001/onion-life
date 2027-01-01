package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val collardGreensRaw = Nutrition(
    name = "Collard Greens, Raw",
    state = "Raw",
    foodState = "Collards, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 32.0,
    proteinGrams = 3.02,
    carbohydrateGrams = 5.42,
    sugarGrams = 0.46,
    fatGrams = 0.61,
    saturatedFatGrams = 0.055,
    fibreGrams = 4.0,
    sodiumMg = 17.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 35.3),
    minerals = mapOf("Calcium (mg)" to 232.0, "Iron (mg)" to 0.47, "Potassium (mg)" to 213.0),
    source = "USDA SR28 NDB 11161, https://fdc.nal.usda.gov/download-datasets/",
)
