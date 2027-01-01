package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val peeledGarlicRaw = Nutrition(
    name = "Peeled Garlic, Raw",
    state = "Raw",
    foodState = "Garlic, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 149.0,
    proteinGrams = 6.36,
    carbohydrateGrams = 33.06,
    sugarGrams = 1.0,
    fatGrams = 0.5,
    saturatedFatGrams = 0.089,
    fibreGrams = 2.1,
    sodiumMg = 17.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 31.2),
    minerals = mapOf("Calcium (mg)" to 181.0, "Iron (mg)" to 1.7, "Potassium (mg)" to 401.0),
    source = "USDA SR28 NDB 11215, https://fdc.nal.usda.gov/download-datasets/",
)
