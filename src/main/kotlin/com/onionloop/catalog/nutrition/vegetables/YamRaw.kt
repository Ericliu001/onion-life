package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val yamRaw = Nutrition(
    name = "Yam, Raw",
    state = "Raw",
    foodState = "Yam, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 118.0,
    proteinGrams = 1.53,
    carbohydrateGrams = 27.88,
    sugarGrams = 0.5,
    fatGrams = 0.17,
    saturatedFatGrams = 0.037,
    fibreGrams = 4.1,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 17.1),
    minerals = mapOf("Calcium (mg)" to 17.0, "Iron (mg)" to 0.54, "Potassium (mg)" to 816.0),
    source = "USDA SR28 NDB 11601, https://fdc.nal.usda.gov/download-datasets/",
)
