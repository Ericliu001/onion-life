package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val fennelBulbRaw = Nutrition(
    name = "Fennel Bulb, Raw",
    state = "Raw",
    foodState = "Fennel, bulb, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 31.0,
    proteinGrams = 1.24,
    carbohydrateGrams = 7.3,
    sugarGrams = 3.93,
    fatGrams = 0.2,
    saturatedFatGrams = 0.09,
    fibreGrams = 3.1,
    sodiumMg = 52.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 12.0),
    minerals = mapOf("Calcium (mg)" to 49.0, "Iron (mg)" to 0.73, "Potassium (mg)" to 414.0),
    source = "USDA SR28 NDB 11957, https://fdc.nal.usda.gov/download-datasets/",
)
