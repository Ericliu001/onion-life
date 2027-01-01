package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val lettuceRaw = Nutrition(
    name = "Lettuce, Raw",
    state = "Raw",
    foodState = "Lettuce, green leaf, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 15.0,
    proteinGrams = 1.36,
    carbohydrateGrams = 2.87,
    sugarGrams = 0.78,
    fatGrams = 0.15,
    saturatedFatGrams = 0.02,
    fibreGrams = 1.3,
    sodiumMg = 28.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 9.2),
    minerals = mapOf("Calcium (mg)" to 36.0, "Iron (mg)" to 0.86, "Potassium (mg)" to 194.0),
    source = "USDA SR28 NDB 11253, https://fdc.nal.usda.gov/download-datasets/",
)
