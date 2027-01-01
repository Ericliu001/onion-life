package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenOnionRingsUnprepared = Nutrition(
    name = "Frozen Onion Rings, Unprepared",
    state = "Unprepared",
    foodState = "Onion rings, breaded, par fried, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 258.0,
    proteinGrams = 3.15,
    carbohydrateGrams = 30.53,
    sugarGrams = null,
    fatGrams = 14.1,
    saturatedFatGrams = 4.534,
    fibreGrams = 1.8,
    sodiumMg = 246.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.6),
    minerals = mapOf("Calcium (mg)" to 46.0, "Iron (mg)" to 0.93, "Potassium (mg)" to 190.0),
    source = "USDA SR28 NDB 11295, https://fdc.nal.usda.gov/download-datasets/",
)
