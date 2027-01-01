package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val limeRaw = Nutrition(
    name = "Lime, Raw",
    state = "Raw",
    foodState = "Limes, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 30.0,
    proteinGrams = 0.7,
    carbohydrateGrams = 10.54,
    sugarGrams = 1.69,
    fatGrams = 0.2,
    saturatedFatGrams = 0.022,
    fibreGrams = 2.8,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 29.1),
    minerals = mapOf("Calcium (mg)" to 33.0, "Iron (mg)" to 0.6, "Potassium (mg)" to 102.0),
    source = "USDA SR28 NDB 09159, https://fdc.nal.usda.gov/download-datasets/",
)
