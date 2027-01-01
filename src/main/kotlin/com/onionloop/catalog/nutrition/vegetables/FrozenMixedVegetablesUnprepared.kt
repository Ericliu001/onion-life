package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenMixedVegetablesUnprepared = Nutrition(
    name = "Frozen Mixed Vegetables, Unprepared",
    state = "Unprepared",
    foodState = "Vegetables, mixed, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 72.0,
    proteinGrams = 3.33,
    carbohydrateGrams = 13.47,
    sugarGrams = null,
    fatGrams = 0.52,
    saturatedFatGrams = 0.098,
    fibreGrams = 4.0,
    sodiumMg = 47.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 10.4),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.95, "Potassium (mg)" to 212.0),
    source = "USDA SR28 NDB 11583, https://fdc.nal.usda.gov/download-datasets/",
)
