package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenPierogiUnprepared = Nutrition(
    name = "Frozen Pierogi, Unprepared",
    state = "Unprepared",
    foodState = "Dumpling, potato- or cheese-filled, frozen",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 195.0,
    proteinGrams = 5.26,
    carbohydrateGrams = 29.64,
    sugarGrams = 1.75,
    fatGrams = 6.14,
    saturatedFatGrams = 1.316,
    fibreGrams = 0.9,
    sodiumMg = 474.0,
    cholesterolMg = 4.0,
    vitamins = mapOf("C (mg)" to 5.3),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 1.26, "Potassium (mg)" to 107.0),
    source = "USDA SR28 NDB 32025, https://fdc.nal.usda.gov/download-datasets/",
)
