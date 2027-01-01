package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenAsparagusUnprepared = Nutrition(
    name = "Frozen Asparagus, Unprepared",
    state = "Unprepared",
    foodState = "Asparagus, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 24.0,
    proteinGrams = 3.23,
    carbohydrateGrams = 4.1,
    sugarGrams = null,
    fatGrams = 0.23,
    saturatedFatGrams = 0.052,
    fibreGrams = 1.9,
    sodiumMg = 8.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 31.8),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.73, "Potassium (mg)" to 253.0),
    source = "USDA SR28 NDB 11018, https://fdc.nal.usda.gov/download-datasets/",
)
