package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val picklingCucumberRaw = Nutrition(
    name = "Pickling Cucumber, Raw",
    state = "Raw",
    foodState = "Cucumber, with peel, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 15.0,
    proteinGrams = 0.65,
    carbohydrateGrams = 3.63,
    sugarGrams = 1.67,
    fatGrams = 0.11,
    saturatedFatGrams = 0.037,
    fibreGrams = 0.5,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.8),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.28, "Potassium (mg)" to 147.0),
    source = "USDA SR28 NDB 11205, https://fdc.nal.usda.gov/download-datasets/",
)
