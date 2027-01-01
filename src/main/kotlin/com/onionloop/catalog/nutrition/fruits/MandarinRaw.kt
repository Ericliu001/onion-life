package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mandarinRaw = Nutrition(
    name = "Mandarin, Raw",
    state = "Raw",
    foodState = "Tangerines, (mandarin oranges), raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 53.0,
    proteinGrams = 0.81,
    carbohydrateGrams = 13.34,
    sugarGrams = 10.58,
    fatGrams = 0.31,
    saturatedFatGrams = 0.039,
    fibreGrams = 1.8,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 26.7),
    minerals = mapOf("Calcium (mg)" to 37.0, "Iron (mg)" to 0.15, "Potassium (mg)" to 166.0),
    source = "USDA SR28 NDB 09218, https://fdc.nal.usda.gov/download-datasets/",
)
