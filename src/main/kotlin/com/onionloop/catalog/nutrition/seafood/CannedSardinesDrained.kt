package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedSardinesDrained = Nutrition(
    name = "Canned Sardines, Drained",
    state = "Drained",
    foodState = "Fish, sardine, Atlantic, canned in oil, drained solids with bone",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 208.0,
    proteinGrams = 24.62,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 11.45,
    saturatedFatGrams = 1.528,
    fibreGrams = 0.0,
    sodiumMg = 307.0,
    cholesterolMg = 142.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 382.0, "Iron (mg)" to 2.92, "Potassium (mg)" to 397.0),
    source = "USDA SR28 NDB 15088, https://fdc.nal.usda.gov/download-datasets/",
)
