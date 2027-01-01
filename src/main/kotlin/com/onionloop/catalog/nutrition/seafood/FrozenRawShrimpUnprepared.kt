package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenRawShrimpUnprepared = Nutrition(
    name = "Frozen Raw Shrimp, Unprepared",
    state = "Unprepared",
    foodState = "Crustaceans, shrimp, mixed species, raw (may have been previously frozen)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 71.0,
    proteinGrams = 13.61,
    carbohydrateGrams = 0.91,
    sugarGrams = 0.0,
    fatGrams = 1.01,
    saturatedFatGrams = 0.261,
    fibreGrams = 0.0,
    sodiumMg = 566.0,
    cholesterolMg = 126.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 54.0, "Iron (mg)" to 0.21, "Potassium (mg)" to 113.0),
    source = "USDA SR28 NDB 15149, https://fdc.nal.usda.gov/download-datasets/",
)
