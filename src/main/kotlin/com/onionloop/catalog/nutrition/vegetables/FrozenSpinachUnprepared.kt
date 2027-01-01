package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenSpinachUnprepared = Nutrition(
    name = "Frozen Spinach, Unprepared",
    state = "Unprepared",
    foodState = "Spinach, frozen, chopped or leaf, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 29.0,
    proteinGrams = 3.63,
    carbohydrateGrams = 4.21,
    sugarGrams = 0.65,
    fatGrams = 0.57,
    saturatedFatGrams = 0.041,
    fibreGrams = 2.9,
    sodiumMg = 74.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.5),
    minerals = mapOf("Calcium (mg)" to 129.0, "Iron (mg)" to 1.89, "Potassium (mg)" to 346.0),
    source = "USDA SR28 NDB 11463, https://fdc.nal.usda.gov/download-datasets/",
)
