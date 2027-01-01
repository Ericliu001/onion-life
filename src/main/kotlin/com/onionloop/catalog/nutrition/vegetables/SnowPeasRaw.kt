package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val snowPeasRaw = Nutrition(
    name = "Snow Peas, Raw",
    state = "Raw",
    foodState = "Peas, edible-podded, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 42.0,
    proteinGrams = 2.8,
    carbohydrateGrams = 7.55,
    sugarGrams = 4.0,
    fatGrams = 0.2,
    saturatedFatGrams = 0.039,
    fibreGrams = 2.6,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 60.0),
    minerals = mapOf("Calcium (mg)" to 43.0, "Iron (mg)" to 2.08, "Potassium (mg)" to 200.0),
    source = "USDA SR28 NDB 11300, https://fdc.nal.usda.gov/download-datasets/",
)
