package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val broccoliRaw = Nutrition(
    name = "Broccoli, Raw",
    state = "Raw",
    foodState = "Broccoli, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 34.0,
    proteinGrams = 2.82,
    carbohydrateGrams = 6.64,
    sugarGrams = 1.7,
    fatGrams = 0.37,
    saturatedFatGrams = 0.039,
    fibreGrams = 2.6,
    sodiumMg = 33.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 89.2),
    minerals = mapOf("Calcium (mg)" to 47.0, "Iron (mg)" to 0.73, "Potassium (mg)" to 316.0),
    source = "USDA SR28 NDB 11090, https://fdc.nal.usda.gov/download-datasets/",
)
