package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBlackberriesUnprepared = Nutrition(
    name = "Frozen Blackberries, Unprepared",
    state = "Unprepared",
    foodState = "Blackberries, frozen, unsweetened",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 64.0,
    proteinGrams = 1.18,
    carbohydrateGrams = 15.67,
    sugarGrams = 10.67,
    fatGrams = 0.43,
    saturatedFatGrams = 0.015,
    fibreGrams = 5.0,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.1),
    minerals = mapOf("Calcium (mg)" to 29.0, "Iron (mg)" to 0.8, "Potassium (mg)" to 140.0),
    source = "USDA SR28 NDB 09048, https://fdc.nal.usda.gov/download-datasets/",
)
