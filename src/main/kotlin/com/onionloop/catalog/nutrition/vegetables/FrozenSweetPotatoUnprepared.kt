package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenSweetPotatoUnprepared = Nutrition(
    name = "Frozen Sweet Potato, Unprepared",
    state = "Unprepared",
    foodState = "Sweet potato, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 96.0,
    proteinGrams = 1.71,
    carbohydrateGrams = 22.22,
    sugarGrams = null,
    fatGrams = 0.18,
    saturatedFatGrams = 0.039,
    fibreGrams = 1.7,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 13.3),
    minerals = mapOf("Calcium (mg)" to 37.0, "Iron (mg)" to 0.53, "Potassium (mg)" to 365.0),
    source = "USDA SR28 NDB 11516, https://fdc.nal.usda.gov/download-datasets/",
)
