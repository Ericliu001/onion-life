package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val asianPearRaw = Nutrition(
    name = "Asian Pear, Raw",
    state = "Raw",
    foodState = "Pears, asian, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 42.0,
    proteinGrams = 0.5,
    carbohydrateGrams = 10.65,
    sugarGrams = 7.05,
    fatGrams = 0.23,
    saturatedFatGrams = 0.012,
    fibreGrams = 3.6,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.8),
    minerals = mapOf("Calcium (mg)" to 4.0, "Iron (mg)" to 0.0, "Potassium (mg)" to 121.0),
    source = "USDA SR28 NDB 09340, https://fdc.nal.usda.gov/download-datasets/",
)
