package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBellPepperUnprepared = Nutrition(
    name = "Frozen Bell Pepper, Unprepared",
    state = "Unprepared",
    foodState = "Peppers, sweet, red, frozen, chopped, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 20.0,
    proteinGrams = 1.08,
    carbohydrateGrams = 4.45,
    sugarGrams = 3.26,
    fatGrams = 0.21,
    saturatedFatGrams = 0.031,
    fibreGrams = 1.6,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 58.7),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.62, "Potassium (mg)" to 91.0),
    source = "USDA SR28 NDB 11917, https://fdc.nal.usda.gov/download-datasets/",
)
