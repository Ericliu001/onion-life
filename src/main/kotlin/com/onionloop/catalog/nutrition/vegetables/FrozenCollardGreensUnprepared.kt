package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCollardGreensUnprepared = Nutrition(
    name = "Frozen Collard Greens, Unprepared",
    state = "Unprepared",
    foodState = "Collards, frozen, chopped, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 33.0,
    proteinGrams = 2.69,
    carbohydrateGrams = 6.46,
    sugarGrams = null,
    fatGrams = 0.37,
    saturatedFatGrams = 0.048,
    fibreGrams = 3.6,
    sodiumMg = 48.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 40.0),
    minerals = mapOf("Calcium (mg)" to 201.0, "Iron (mg)" to 1.07, "Potassium (mg)" to 253.0),
    source = "USDA SR28 NDB 11163, https://fdc.nal.usda.gov/download-datasets/",
)
