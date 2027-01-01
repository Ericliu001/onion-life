package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sweetCherriesRaw = Nutrition(
    name = "Sweet Cherries, Raw",
    state = "Raw",
    foodState = "Cherries, sweet, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 63.0,
    proteinGrams = 1.06,
    carbohydrateGrams = 16.01,
    sugarGrams = 12.82,
    fatGrams = 0.2,
    saturatedFatGrams = 0.038,
    fibreGrams = 2.1,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 7.0),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.36, "Potassium (mg)" to 222.0),
    source = "USDA SR28 NDB 09070, https://fdc.nal.usda.gov/download-datasets/",
)
