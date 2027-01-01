package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val nectarineRaw = Nutrition(
    name = "Nectarine, Raw",
    state = "Raw",
    foodState = "Nectarines, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 44.0,
    proteinGrams = 1.06,
    carbohydrateGrams = 10.55,
    sugarGrams = 7.89,
    fatGrams = 0.32,
    saturatedFatGrams = 0.025,
    fibreGrams = 1.7,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.4),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.28, "Potassium (mg)" to 201.0),
    source = "USDA SR28 NDB 09191, https://fdc.nal.usda.gov/download-datasets/",
)
