package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val basilRaw = Nutrition(
    name = "Basil, Raw",
    state = "Raw",
    foodState = "Basil, fresh",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 23.0,
    proteinGrams = 3.15,
    carbohydrateGrams = 2.65,
    sugarGrams = 0.3,
    fatGrams = 0.64,
    saturatedFatGrams = 0.041,
    fibreGrams = 1.6,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 18.0),
    minerals = mapOf("Calcium (mg)" to 177.0, "Iron (mg)" to 3.17, "Potassium (mg)" to 295.0),
    source = "USDA SR28 NDB 02044, https://fdc.nal.usda.gov/download-datasets/",
)
