package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val asparagusRaw = Nutrition(
    name = "Asparagus, Raw",
    state = "Raw",
    foodState = "Asparagus, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 20.0,
    proteinGrams = 2.2,
    carbohydrateGrams = 3.88,
    sugarGrams = 1.88,
    fatGrams = 0.12,
    saturatedFatGrams = 0.04,
    fibreGrams = 2.1,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.6),
    minerals = mapOf("Calcium (mg)" to 24.0, "Iron (mg)" to 2.14, "Potassium (mg)" to 202.0),
    source = "USDA SR28 NDB 11011, https://fdc.nal.usda.gov/download-datasets/",
)
