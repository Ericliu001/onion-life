package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val celeriacRaw = Nutrition(
    name = "Celeriac, Raw",
    state = "Raw",
    foodState = "Celeriac, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 42.0,
    proteinGrams = 1.5,
    carbohydrateGrams = 9.2,
    sugarGrams = 1.6,
    fatGrams = 0.3,
    saturatedFatGrams = 0.079,
    fibreGrams = 1.8,
    sodiumMg = 100.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 8.0),
    minerals = mapOf("Calcium (mg)" to 43.0, "Iron (mg)" to 0.7, "Potassium (mg)" to 300.0),
    source = "USDA SR28 NDB 11141, https://fdc.nal.usda.gov/download-datasets/",
)
