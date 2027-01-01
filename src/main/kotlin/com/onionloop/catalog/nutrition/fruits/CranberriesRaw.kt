package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cranberriesRaw = Nutrition(
    name = "Cranberries, Raw",
    state = "Raw",
    foodState = "Cranberries, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 46.0,
    proteinGrams = 0.46,
    carbohydrateGrams = 11.97,
    sugarGrams = 4.27,
    fatGrams = 0.13,
    saturatedFatGrams = 0.008,
    fibreGrams = 3.6,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 14.0),
    minerals = mapOf("Calcium (mg)" to 8.0, "Iron (mg)" to 0.23, "Potassium (mg)" to 80.0),
    source = "USDA SR28 NDB 09078, https://fdc.nal.usda.gov/download-datasets/",
)
