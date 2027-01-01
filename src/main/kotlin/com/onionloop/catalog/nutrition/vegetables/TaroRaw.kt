package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val taroRaw = Nutrition(
    name = "Taro, Raw",
    state = "Raw",
    foodState = "Taro, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 112.0,
    proteinGrams = 1.5,
    carbohydrateGrams = 26.46,
    sugarGrams = 0.4,
    fatGrams = 0.2,
    saturatedFatGrams = 0.041,
    fibreGrams = 4.1,
    sodiumMg = 11.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.5),
    minerals = mapOf("Calcium (mg)" to 43.0, "Iron (mg)" to 0.55, "Potassium (mg)" to 591.0),
    source = "USDA SR28 NDB 11518, https://fdc.nal.usda.gov/download-datasets/",
)
