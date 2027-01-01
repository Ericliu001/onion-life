package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val passionFruitRaw = Nutrition(
    name = "Passion Fruit, Raw",
    state = "Raw",
    foodState = "Passion-fruit, (granadilla), purple, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 97.0,
    proteinGrams = 2.2,
    carbohydrateGrams = 23.38,
    sugarGrams = 11.2,
    fatGrams = 0.7,
    saturatedFatGrams = 0.059,
    fibreGrams = 10.4,
    sodiumMg = 28.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 30.0),
    minerals = mapOf("Calcium (mg)" to 12.0, "Iron (mg)" to 1.6, "Potassium (mg)" to 348.0),
    source = "USDA SR28 NDB 09231, https://fdc.nal.usda.gov/download-datasets/",
)
