package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val turnipRaw = Nutrition(
    name = "Turnip, Raw",
    state = "Raw",
    foodState = "Turnips, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 28.0,
    proteinGrams = 0.9,
    carbohydrateGrams = 6.43,
    sugarGrams = 3.8,
    fatGrams = 0.1,
    saturatedFatGrams = 0.011,
    fibreGrams = 1.8,
    sodiumMg = 67.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 21.0),
    minerals = mapOf("Calcium (mg)" to 30.0, "Iron (mg)" to 0.3, "Potassium (mg)" to 191.0),
    source = "USDA SR28 NDB 11564, https://fdc.nal.usda.gov/download-datasets/",
)
