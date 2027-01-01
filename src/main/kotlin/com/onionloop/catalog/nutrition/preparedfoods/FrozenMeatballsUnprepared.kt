package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenMeatballsUnprepared = Nutrition(
    name = "Frozen Meatballs, Unprepared",
    state = "Unprepared",
    foodState = "Meatballs, frozen, Italian style",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 286.0,
    proteinGrams = 14.4,
    carbohydrateGrams = 8.06,
    sugarGrams = 3.47,
    fatGrams = 22.21,
    saturatedFatGrams = 7.627,
    fibreGrams = 2.3,
    sodiumMg = 666.0,
    cholesterolMg = 66.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 80.0, "Iron (mg)" to 1.77, "Potassium (mg)" to 296.0),
    source = "USDA SR28 NDB 07972, https://fdc.nal.usda.gov/download-datasets/",
)
