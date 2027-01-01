package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenHashBrownsUnprepared = Nutrition(
    name = "Frozen Hash Browns, Unprepared",
    state = "Unprepared",
    foodState = "Potatoes, hash brown, frozen, plain, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 82.0,
    proteinGrams = 2.06,
    carbohydrateGrams = 17.72,
    sugarGrams = null,
    fatGrams = 0.62,
    saturatedFatGrams = 0.163,
    fibreGrams = 1.4,
    sodiumMg = 22.0,
    cholesterolMg = null,
    vitamins = mapOf("C (mg)" to 8.2),
    minerals = mapOf("Calcium (mg)" to 10.0, "Iron (mg)" to 0.98, "Potassium (mg)" to 285.0),
    source = "USDA SR28 NDB 11390, https://fdc.nal.usda.gov/download-datasets/",
)
