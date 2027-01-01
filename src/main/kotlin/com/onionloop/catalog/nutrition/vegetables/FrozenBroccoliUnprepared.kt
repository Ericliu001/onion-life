package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBroccoliUnprepared = Nutrition(
    name = "Frozen Broccoli, Unprepared",
    state = "Unprepared",
    foodState = "Broccoli, frozen, chopped, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 26.0,
    proteinGrams = 2.81,
    carbohydrateGrams = 4.78,
    sugarGrams = 1.35,
    fatGrams = 0.29,
    saturatedFatGrams = 0.044,
    fibreGrams = 3.0,
    sodiumMg = 24.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 56.4),
    minerals = mapOf("Calcium (mg)" to 56.0, "Iron (mg)" to 0.81, "Potassium (mg)" to 212.0),
    source = "USDA SR28 NDB 11092, https://fdc.nal.usda.gov/download-datasets/",
)
