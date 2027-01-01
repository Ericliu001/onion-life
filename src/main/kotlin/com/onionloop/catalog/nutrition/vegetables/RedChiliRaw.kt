package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val redChiliRaw = Nutrition(
    name = "Red Chili, Raw",
    state = "Raw",
    foodState = "Peppers, hot chili, red, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 40.0,
    proteinGrams = 1.87,
    carbohydrateGrams = 8.81,
    sugarGrams = 5.3,
    fatGrams = 0.44,
    saturatedFatGrams = 0.042,
    fibreGrams = 1.5,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 143.7),
    minerals = mapOf("Calcium (mg)" to 14.0, "Iron (mg)" to 1.03, "Potassium (mg)" to 322.0),
    source = "USDA SR28 NDB 11819, https://fdc.nal.usda.gov/download-datasets/",
)
