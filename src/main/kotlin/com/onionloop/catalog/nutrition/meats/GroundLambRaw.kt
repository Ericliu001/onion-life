package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundLambRaw = Nutrition(
    name = "Ground Lamb, Raw",
    state = "Raw",
    foodState = "Lamb, ground, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 282.0,
    proteinGrams = 16.56,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 23.41,
    saturatedFatGrams = 10.19,
    fibreGrams = 0.0,
    sodiumMg = 59.0,
    cholesterolMg = 73.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 1.55, "Potassium (mg)" to 222.0),
    source = "USDA SR28 NDB 17224, https://fdc.nal.usda.gov/download-datasets/",
)
