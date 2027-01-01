package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val parsleyRaw = Nutrition(
    name = "Parsley, Raw",
    state = "Raw",
    foodState = "Parsley, fresh",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 36.0,
    proteinGrams = 2.97,
    carbohydrateGrams = 6.33,
    sugarGrams = 0.85,
    fatGrams = 0.79,
    saturatedFatGrams = 0.132,
    fibreGrams = 3.3,
    sodiumMg = 56.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 133.0),
    minerals = mapOf("Calcium (mg)" to 138.0, "Iron (mg)" to 6.2, "Potassium (mg)" to 554.0),
    source = "USDA SR28 NDB 11297, https://fdc.nal.usda.gov/download-datasets/",
)
