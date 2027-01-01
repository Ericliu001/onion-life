package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCodFilletUnprepared = Nutrition(
    name = "Frozen Cod Fillet, Unprepared",
    state = "Unprepared",
    foodState = "Fish, cod, Atlantic, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 82.0,
    proteinGrams = 17.81,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 0.67,
    saturatedFatGrams = 0.131,
    fibreGrams = 0.0,
    sodiumMg = 54.0,
    cholesterolMg = 43.0,
    vitamins = mapOf("C (mg)" to 1.0),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.38, "Potassium (mg)" to 413.0),
    source = "USDA SR28 NDB 15015, https://fdc.nal.usda.gov/download-datasets/",
)
