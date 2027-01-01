package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenSourCherriesUnprepared = Nutrition(
    name = "Frozen Sour Cherries, Unprepared",
    state = "Unprepared",
    foodState = "Cherries, sour, red, frozen, unsweetened",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 46.0,
    proteinGrams = 0.92,
    carbohydrateGrams = 11.02,
    sugarGrams = 9.02,
    fatGrams = 0.44,
    saturatedFatGrams = 0.1,
    fibreGrams = 1.6,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.7),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.53, "Potassium (mg)" to 124.0),
    source = "USDA SR28 NDB 09068, https://fdc.nal.usda.gov/download-datasets/",
)
