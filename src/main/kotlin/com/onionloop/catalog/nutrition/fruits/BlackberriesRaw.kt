package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val blackberriesRaw = Nutrition(
    name = "Blackberries, Raw",
    state = "Raw",
    foodState = "Blackberries, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 43.0,
    proteinGrams = 1.39,
    carbohydrateGrams = 9.61,
    sugarGrams = 4.88,
    fatGrams = 0.49,
    saturatedFatGrams = 0.014,
    fibreGrams = 5.3,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 21.0),
    minerals = mapOf("Calcium (mg)" to 29.0, "Iron (mg)" to 0.62, "Potassium (mg)" to 162.0),
    source = "USDA SR28 NDB 09042, https://fdc.nal.usda.gov/download-datasets/",
)
