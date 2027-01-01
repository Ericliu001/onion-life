package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenChoppedOnionUnprepared = Nutrition(
    name = "Frozen Chopped Onion, Unprepared",
    state = "Unprepared",
    foodState = "Onions, frozen, chopped, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 29.0,
    proteinGrams = 0.79,
    carbohydrateGrams = 6.82,
    sugarGrams = null,
    fatGrams = 0.1,
    saturatedFatGrams = 0.017,
    fibreGrams = 1.8,
    sodiumMg = 12.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.3),
    minerals = mapOf("Calcium (mg)" to 17.0, "Iron (mg)" to 0.33, "Potassium (mg)" to 124.0),
    source = "USDA SR28 NDB 11287, https://fdc.nal.usda.gov/download-datasets/",
)
