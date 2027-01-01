package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBlueberriesUnprepared = Nutrition(
    name = "Frozen Blueberries, Unprepared",
    state = "Unprepared",
    foodState = "Blueberries, frozen, unsweetened",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 51.0,
    proteinGrams = 0.42,
    carbohydrateGrams = 12.17,
    sugarGrams = 8.45,
    fatGrams = 0.64,
    saturatedFatGrams = 0.053,
    fibreGrams = 2.7,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.5),
    minerals = mapOf("Calcium (mg)" to 8.0, "Iron (mg)" to 0.18, "Potassium (mg)" to 54.0),
    source = "USDA SR28 NDB 09054, https://fdc.nal.usda.gov/download-datasets/",
)
