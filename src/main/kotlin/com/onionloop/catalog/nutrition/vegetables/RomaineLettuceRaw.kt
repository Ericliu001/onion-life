package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val romaineLettuceRaw = Nutrition(
    name = "Romaine Lettuce, Raw",
    state = "Raw",
    foodState = "Lettuce, cos or romaine, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 17.0,
    proteinGrams = 1.23,
    carbohydrateGrams = 3.29,
    sugarGrams = 1.19,
    fatGrams = 0.3,
    saturatedFatGrams = 0.039,
    fibreGrams = 2.1,
    sodiumMg = 8.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.0),
    minerals = mapOf("Calcium (mg)" to 33.0, "Iron (mg)" to 0.97, "Potassium (mg)" to 247.0),
    source = "USDA SR28 NDB 11251, https://fdc.nal.usda.gov/download-datasets/",
)
