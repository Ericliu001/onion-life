package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mustardGreensRaw = Nutrition(
    name = "Mustard Greens, Raw",
    state = "Raw",
    foodState = "Mustard greens, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 27.0,
    proteinGrams = 2.86,
    carbohydrateGrams = 4.67,
    sugarGrams = 1.32,
    fatGrams = 0.42,
    saturatedFatGrams = 0.01,
    fibreGrams = 3.2,
    sodiumMg = 20.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 70.0),
    minerals = mapOf("Calcium (mg)" to 115.0, "Iron (mg)" to 1.64, "Potassium (mg)" to 384.0),
    source = "USDA SR28 NDB 11270, https://fdc.nal.usda.gov/download-datasets/",
)
