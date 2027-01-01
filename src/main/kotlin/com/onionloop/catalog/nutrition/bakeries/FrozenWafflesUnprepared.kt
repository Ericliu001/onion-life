package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenWafflesUnprepared = Nutrition(
    name = "Frozen Waffles, Unprepared",
    state = "Unprepared",
    foodState = "Waffles, plain, frozen, ready-to-heat",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 285.0,
    proteinGrams = 6.47,
    carbohydrateGrams = 42.98,
    sugarGrams = 4.91,
    fatGrams = 9.7,
    saturatedFatGrams = 1.531,
    fibreGrams = 2.2,
    sodiumMg = 638.0,
    cholesterolMg = 14.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 308.0, "Iron (mg)" to 5.61, "Potassium (mg)" to 125.0),
    source = "USDA SR28 NDB 18365, https://fdc.nal.usda.gov/download-datasets/",
)
