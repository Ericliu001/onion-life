package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val scallopsRaw = Nutrition(
    name = "Scallops, Raw",
    state = "Raw",
    foodState = "Mollusks, scallop, mixed species, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 69.0,
    proteinGrams = 12.06,
    carbohydrateGrams = 3.18,
    sugarGrams = 0.0,
    fatGrams = 0.49,
    saturatedFatGrams = 0.128,
    fibreGrams = 0.0,
    sodiumMg = 392.0,
    cholesterolMg = 24.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.38, "Potassium (mg)" to 205.0),
    source = "USDA SR28 NDB 15172, https://fdc.nal.usda.gov/download-datasets/",
)
