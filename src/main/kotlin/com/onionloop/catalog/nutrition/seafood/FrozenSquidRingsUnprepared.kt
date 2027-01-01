package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenSquidRingsUnprepared = Nutrition(
    name = "Frozen Squid Rings, Unprepared",
    state = "Unprepared",
    foodState = "Mollusks, squid, mixed species, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 92.0,
    proteinGrams = 15.58,
    carbohydrateGrams = 3.08,
    sugarGrams = 0.0,
    fatGrams = 1.38,
    saturatedFatGrams = 0.358,
    fibreGrams = 0.0,
    sodiumMg = 44.0,
    cholesterolMg = 233.0,
    vitamins = mapOf("C (mg)" to 4.7),
    minerals = mapOf("Calcium (mg)" to 32.0, "Iron (mg)" to 0.68, "Potassium (mg)" to 246.0),
    source = "USDA SR28 NDB 15175, https://fdc.nal.usda.gov/download-datasets/",
)
