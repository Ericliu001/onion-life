package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val lemonRaw = Nutrition(
    name = "Lemon, Raw",
    state = "Raw",
    foodState = "Lemons, raw, without peel",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 29.0,
    proteinGrams = 1.1,
    carbohydrateGrams = 9.32,
    sugarGrams = 2.5,
    fatGrams = 0.3,
    saturatedFatGrams = 0.039,
    fibreGrams = 2.8,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 53.0),
    minerals = mapOf("Calcium (mg)" to 26.0, "Iron (mg)" to 0.6, "Potassium (mg)" to 138.0),
    source = "USDA SR28 NDB 09150, https://fdc.nal.usda.gov/download-datasets/",
)
