package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mintRaw = Nutrition(
    name = "Mint, Raw",
    state = "Raw",
    foodState = "Peppermint, fresh",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 70.0,
    proteinGrams = 3.75,
    carbohydrateGrams = 14.89,
    sugarGrams = null,
    fatGrams = 0.94,
    saturatedFatGrams = 0.246,
    fibreGrams = 8.0,
    sodiumMg = 31.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 31.8),
    minerals = mapOf("Calcium (mg)" to 243.0, "Iron (mg)" to 5.08, "Potassium (mg)" to 569.0),
    source = "USDA SR28 NDB 02064, https://fdc.nal.usda.gov/download-datasets/",
)
