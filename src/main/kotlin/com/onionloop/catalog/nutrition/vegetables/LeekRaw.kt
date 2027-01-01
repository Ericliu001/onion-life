package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val leekRaw = Nutrition(
    name = "Leek, Raw",
    state = "Raw",
    foodState = "Leeks, (bulb and lower leaf-portion), raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 61.0,
    proteinGrams = 1.5,
    carbohydrateGrams = 14.15,
    sugarGrams = 3.9,
    fatGrams = 0.3,
    saturatedFatGrams = 0.04,
    fibreGrams = 1.8,
    sodiumMg = 20.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 12.0),
    minerals = mapOf("Calcium (mg)" to 59.0, "Iron (mg)" to 2.1, "Potassium (mg)" to 180.0),
    source = "USDA SR28 NDB 11246, https://fdc.nal.usda.gov/download-datasets/",
)
