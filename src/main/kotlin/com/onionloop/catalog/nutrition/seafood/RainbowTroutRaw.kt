package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val rainbowTroutRaw = Nutrition(
    name = "Rainbow Trout, Raw",
    state = "Raw",
    foodState = "Fish, trout, rainbow, farmed, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 141.0,
    proteinGrams = 19.94,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 6.18,
    saturatedFatGrams = 1.383,
    fibreGrams = 0.0,
    sodiumMg = 51.0,
    cholesterolMg = 59.0,
    vitamins = mapOf("C (mg)" to 2.9),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.31, "Potassium (mg)" to 377.0),
    source = "USDA SR28 NDB 15240, https://fdc.nal.usda.gov/download-datasets/",
)
