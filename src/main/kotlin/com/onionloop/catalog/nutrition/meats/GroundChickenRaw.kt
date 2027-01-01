package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundChickenRaw = Nutrition(
    name = "Ground Chicken, Raw",
    state = "Raw",
    foodState = "Chicken, ground, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 143.0,
    proteinGrams = 17.44,
    carbohydrateGrams = 0.04,
    sugarGrams = 0.0,
    fatGrams = 8.1,
    saturatedFatGrams = 2.301,
    fibreGrams = 0.0,
    sodiumMg = 60.0,
    cholesterolMg = 86.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.82, "Potassium (mg)" to 522.0),
    source = "USDA SR28 NDB 05332, https://fdc.nal.usda.gov/download-datasets/",
)
