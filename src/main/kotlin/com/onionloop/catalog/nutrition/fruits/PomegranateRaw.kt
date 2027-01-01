package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pomegranateRaw = Nutrition(
    name = "Pomegranate, Raw",
    state = "Raw",
    foodState = "Pomegranates, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 83.0,
    proteinGrams = 1.67,
    carbohydrateGrams = 18.7,
    sugarGrams = 13.67,
    fatGrams = 1.17,
    saturatedFatGrams = 0.12,
    fibreGrams = 4.0,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 10.2),
    minerals = mapOf("Calcium (mg)" to 10.0, "Iron (mg)" to 0.3, "Potassium (mg)" to 236.0),
    source = "USDA SR28 NDB 09286, https://fdc.nal.usda.gov/download-datasets/",
)
