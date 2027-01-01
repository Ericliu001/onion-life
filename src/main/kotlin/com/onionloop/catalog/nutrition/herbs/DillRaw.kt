package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val dillRaw = Nutrition(
    name = "Dill, Raw",
    state = "Raw",
    foodState = "Dill weed, fresh",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 43.0,
    proteinGrams = 3.46,
    carbohydrateGrams = 7.02,
    sugarGrams = null,
    fatGrams = 1.12,
    saturatedFatGrams = 0.06,
    fibreGrams = 2.1,
    sodiumMg = 61.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 85.0),
    minerals = mapOf("Calcium (mg)" to 208.0, "Iron (mg)" to 6.59, "Potassium (mg)" to 738.0),
    source = "USDA SR28 NDB 02045, https://fdc.nal.usda.gov/download-datasets/",
)
