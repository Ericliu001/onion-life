package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val plumRaw = Nutrition(
    name = "Plum, Raw",
    state = "Raw",
    foodState = "Plums, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 46.0,
    proteinGrams = 0.7,
    carbohydrateGrams = 11.42,
    sugarGrams = 9.92,
    fatGrams = 0.28,
    saturatedFatGrams = 0.017,
    fibreGrams = 1.4,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 9.5),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.17, "Potassium (mg)" to 157.0),
    source = "USDA SR28 NDB 09279, https://fdc.nal.usda.gov/download-datasets/",
)
