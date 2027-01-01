package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pearRaw = Nutrition(
    name = "Pear, Raw",
    state = "Raw",
    foodState = "Pears, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 57.0,
    proteinGrams = 0.36,
    carbohydrateGrams = 15.23,
    sugarGrams = 9.75,
    fatGrams = 0.14,
    saturatedFatGrams = 0.022,
    fibreGrams = 3.1,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.3),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.18, "Potassium (mg)" to 116.0),
    source = "USDA SR28 NDB 09252, https://fdc.nal.usda.gov/download-datasets/",
)
