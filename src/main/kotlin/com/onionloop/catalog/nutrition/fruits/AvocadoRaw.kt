package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val avocadoRaw = Nutrition(
    name = "Avocado, Raw",
    state = "Raw",
    foodState = "Avocados, raw, all commercial varieties",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 160.0,
    proteinGrams = 2.0,
    carbohydrateGrams = 8.53,
    sugarGrams = 0.66,
    fatGrams = 14.66,
    saturatedFatGrams = 2.126,
    fibreGrams = 6.7,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 10.0),
    minerals = mapOf("Calcium (mg)" to 12.0, "Iron (mg)" to 0.55, "Potassium (mg)" to 485.0),
    source = "USDA SR28 NDB 09037, https://fdc.nal.usda.gov/download-datasets/",
)
