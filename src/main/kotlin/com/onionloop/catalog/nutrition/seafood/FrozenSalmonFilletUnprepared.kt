package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenSalmonFilletUnprepared = Nutrition(
    name = "Frozen Salmon Fillet, Unprepared",
    state = "Unprepared",
    foodState = "Fish, salmon, Atlantic, farmed, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 208.0,
    proteinGrams = 20.42,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 13.42,
    saturatedFatGrams = 3.05,
    fibreGrams = 0.0,
    sodiumMg = 59.0,
    cholesterolMg = 55.0,
    vitamins = mapOf("C (mg)" to 3.9),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.34, "Potassium (mg)" to 363.0),
    source = "USDA SR28 NDB 15236, https://fdc.nal.usda.gov/download-datasets/",
)
