package com.onionloop.catalog.nutrition.mushrooms

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val enokiMushroomRaw = Nutrition(
    name = "Enoki Mushroom, Raw",
    state = "Raw",
    foodState = "Mushrooms, enoki, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 37.0,
    proteinGrams = 2.66,
    carbohydrateGrams = 7.81,
    sugarGrams = 0.22,
    fatGrams = 0.29,
    saturatedFatGrams = 0.02,
    fibreGrams = 2.7,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 0.0, "Iron (mg)" to 1.15, "Potassium (mg)" to 359.0),
    source = "USDA SR28 NDB 11950, https://fdc.nal.usda.gov/download-datasets/",
)
