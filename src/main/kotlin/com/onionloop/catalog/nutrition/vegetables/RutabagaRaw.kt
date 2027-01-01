package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val rutabagaRaw = Nutrition(
    name = "Rutabaga, Raw",
    state = "Raw",
    foodState = "Rutabagas, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 37.0,
    proteinGrams = 1.08,
    carbohydrateGrams = 8.62,
    sugarGrams = 4.46,
    fatGrams = 0.16,
    saturatedFatGrams = 0.027,
    fibreGrams = 2.3,
    sodiumMg = 12.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 25.0),
    minerals = mapOf("Calcium (mg)" to 43.0, "Iron (mg)" to 0.44, "Potassium (mg)" to 305.0),
    source = "USDA SR28 NDB 11435, https://fdc.nal.usda.gov/download-datasets/",
)
