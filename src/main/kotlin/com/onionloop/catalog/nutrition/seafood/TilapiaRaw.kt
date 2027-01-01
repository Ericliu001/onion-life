package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tilapiaRaw = Nutrition(
    name = "Tilapia, Raw",
    state = "Raw",
    foodState = "Fish, tilapia, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 96.0,
    proteinGrams = 20.08,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 1.7,
    saturatedFatGrams = 0.585,
    fibreGrams = 0.0,
    sodiumMg = 52.0,
    cholesterolMg = 50.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 10.0, "Iron (mg)" to 0.56, "Potassium (mg)" to 302.0),
    source = "USDA SR28 NDB 15261, https://fdc.nal.usda.gov/download-datasets/",
)
