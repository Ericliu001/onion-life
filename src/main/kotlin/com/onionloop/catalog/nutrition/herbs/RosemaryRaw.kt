package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val rosemaryRaw = Nutrition(
    name = "Rosemary, Raw",
    state = "Raw",
    foodState = "Rosemary, fresh",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 131.0,
    proteinGrams = 3.31,
    carbohydrateGrams = 20.7,
    sugarGrams = null,
    fatGrams = 5.86,
    saturatedFatGrams = 2.838,
    fibreGrams = 14.1,
    sodiumMg = 26.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 21.8),
    minerals = mapOf("Calcium (mg)" to 317.0, "Iron (mg)" to 6.65, "Potassium (mg)" to 668.0),
    source = "USDA SR28 NDB 02063, https://fdc.nal.usda.gov/download-datasets/",
)
