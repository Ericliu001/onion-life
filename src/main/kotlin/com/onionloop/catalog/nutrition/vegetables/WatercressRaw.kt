package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val watercressRaw = Nutrition(
    name = "Watercress, Raw",
    state = "Raw",
    foodState = "Watercress, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 11.0,
    proteinGrams = 2.3,
    carbohydrateGrams = 1.29,
    sugarGrams = 0.2,
    fatGrams = 0.1,
    saturatedFatGrams = 0.027,
    fibreGrams = 0.5,
    sodiumMg = 41.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 43.0),
    minerals = mapOf("Calcium (mg)" to 120.0, "Iron (mg)" to 0.2, "Potassium (mg)" to 330.0),
    source = "USDA SR28 NDB 11591, https://fdc.nal.usda.gov/download-datasets/",
)
