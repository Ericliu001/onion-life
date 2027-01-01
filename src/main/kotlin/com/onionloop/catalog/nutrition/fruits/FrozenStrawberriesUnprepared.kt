package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenStrawberriesUnprepared = Nutrition(
    name = "Frozen Strawberries, Unprepared",
    state = "Unprepared",
    foodState = "Strawberries, frozen, unsweetened",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 35.0,
    proteinGrams = 0.43,
    carbohydrateGrams = 9.13,
    sugarGrams = 4.56,
    fatGrams = 0.11,
    saturatedFatGrams = 0.006,
    fibreGrams = 2.1,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 41.2),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.75, "Potassium (mg)" to 148.0),
    source = "USDA SR28 NDB 09318, https://fdc.nal.usda.gov/download-datasets/",
)
