package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenEdamameUnprepared = Nutrition(
    name = "Frozen Edamame, Unprepared",
    state = "Unprepared",
    foodState = "Edamame, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 109.0,
    proteinGrams = 11.22,
    carbohydrateGrams = 7.61,
    sugarGrams = 2.48,
    fatGrams = 4.73,
    saturatedFatGrams = null,
    fibreGrams = 4.8,
    sodiumMg = 6.0,
    cholesterolMg = null,
    vitamins = mapOf("C (mg)" to 9.7),
    minerals = mapOf("Calcium (mg)" to 60.0, "Iron (mg)" to 2.11, "Potassium (mg)" to 482.0),
    source = "USDA SR28 NDB 11211, https://fdc.nal.usda.gov/download-datasets/",
)
