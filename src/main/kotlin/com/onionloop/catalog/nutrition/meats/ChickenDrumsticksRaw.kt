package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chickenDrumsticksRaw = Nutrition(
    name = "Chicken Drumsticks, Raw",
    state = "Raw",
    foodState = "Chicken, broilers or fryers, drumstick, meat and skin, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 161.0,
    proteinGrams = 18.08,
    carbohydrateGrams = 0.11,
    sugarGrams = 0.0,
    fatGrams = 9.2,
    saturatedFatGrams = 2.459,
    fibreGrams = 0.0,
    sodiumMg = 106.0,
    cholesterolMg = 92.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 8.0, "Iron (mg)" to 0.71, "Potassium (mg)" to 211.0),
    source = "USDA SR28 NDB 05066, https://fdc.nal.usda.gov/download-datasets/",
)
