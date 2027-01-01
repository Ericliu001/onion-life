package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val watermelonRaw = Nutrition(
    name = "Watermelon, Raw",
    state = "Raw",
    foodState = "Watermelon, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 30.0,
    proteinGrams = 0.61,
    carbohydrateGrams = 7.55,
    sugarGrams = 6.2,
    fatGrams = 0.15,
    saturatedFatGrams = 0.016,
    fibreGrams = 0.4,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 8.1),
    minerals = mapOf("Calcium (mg)" to 7.0, "Iron (mg)" to 0.24, "Potassium (mg)" to 112.0),
    source = "USDA SR28 NDB 09326, https://fdc.nal.usda.gov/download-datasets/",
)
