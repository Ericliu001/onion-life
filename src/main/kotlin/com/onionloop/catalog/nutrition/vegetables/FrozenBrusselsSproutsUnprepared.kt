package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBrusselsSproutsUnprepared = Nutrition(
    name = "Frozen Brussels Sprouts, Unprepared",
    state = "Unprepared",
    foodState = "Brussels sprouts, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 41.0,
    proteinGrams = 3.78,
    carbohydrateGrams = 7.86,
    sugarGrams = null,
    fatGrams = 0.41,
    saturatedFatGrams = 0.084,
    fibreGrams = 3.8,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 74.1),
    minerals = mapOf("Calcium (mg)" to 26.0, "Iron (mg)" to 0.93, "Potassium (mg)" to 370.0),
    source = "USDA SR28 NDB 11100, https://fdc.nal.usda.gov/download-datasets/",
)
