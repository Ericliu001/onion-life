package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundPorkRaw = Nutrition(
    name = "Ground Pork, Raw",
    state = "Raw",
    foodState = "Pork, fresh, ground, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 263.0,
    proteinGrams = 16.88,
    carbohydrateGrams = 0.0,
    sugarGrams = null,
    fatGrams = 21.19,
    saturatedFatGrams = 7.87,
    fibreGrams = 0.0,
    sodiumMg = 56.0,
    cholesterolMg = 72.0,
    vitamins = mapOf("C (mg)" to 0.7),
    minerals = mapOf("Calcium (mg)" to 14.0, "Iron (mg)" to 0.88, "Potassium (mg)" to 287.0),
    source = "USDA SR28 NDB 10219, https://fdc.nal.usda.gov/download-datasets/",
)
