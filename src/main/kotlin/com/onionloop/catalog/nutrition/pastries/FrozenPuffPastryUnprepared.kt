package com.onionloop.catalog.nutrition.pastries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenPuffPastryUnprepared = Nutrition(
    name = "Frozen Puff Pastry, Unprepared",
    state = "Unprepared",
    foodState = "Puff pastry, frozen, ready-to-bake",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 551.0,
    proteinGrams = 7.3,
    carbohydrateGrams = 45.1,
    sugarGrams = 0.74,
    fatGrams = 38.1,
    saturatedFatGrams = 9.643,
    fibreGrams = 1.5,
    sodiumMg = 249.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 10.0, "Iron (mg)" to 2.56, "Potassium (mg)" to 61.0),
    source = "USDA SR28 NDB 18337, https://fdc.nal.usda.gov/download-datasets/",
)
