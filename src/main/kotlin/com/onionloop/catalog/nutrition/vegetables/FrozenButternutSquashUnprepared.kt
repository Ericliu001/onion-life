package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenButternutSquashUnprepared = Nutrition(
    name = "Frozen Butternut Squash, Unprepared",
    state = "Unprepared",
    foodState = "Squash, winter, butternut, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 57.0,
    proteinGrams = 1.76,
    carbohydrateGrams = 14.41,
    sugarGrams = 2.83,
    fatGrams = 0.1,
    saturatedFatGrams = 0.021,
    fibreGrams = 1.3,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.2),
    minerals = mapOf("Calcium (mg)" to 29.0, "Iron (mg)" to 0.88, "Potassium (mg)" to 212.0),
    source = "USDA SR28 NDB 11487, https://fdc.nal.usda.gov/download-datasets/",
)
