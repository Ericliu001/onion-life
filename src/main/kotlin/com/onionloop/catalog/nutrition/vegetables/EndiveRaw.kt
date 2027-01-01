package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val endiveRaw = Nutrition(
    name = "Endive, Raw",
    state = "Raw",
    foodState = "Endive, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 17.0,
    proteinGrams = 1.25,
    carbohydrateGrams = 3.35,
    sugarGrams = 0.25,
    fatGrams = 0.2,
    saturatedFatGrams = 0.048,
    fibreGrams = 3.1,
    sodiumMg = 22.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.5),
    minerals = mapOf("Calcium (mg)" to 52.0, "Iron (mg)" to 0.83, "Potassium (mg)" to 314.0),
    source = "USDA SR28 NDB 11213, https://fdc.nal.usda.gov/download-datasets/",
)
