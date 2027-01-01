package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bokChoyRaw = Nutrition(
    name = "Bok Choy, Raw",
    state = "Raw",
    foodState = "Cabbage, chinese (pak-choi), raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 13.0,
    proteinGrams = 1.5,
    carbohydrateGrams = 2.18,
    sugarGrams = 1.18,
    fatGrams = 0.2,
    saturatedFatGrams = 0.027,
    fibreGrams = 1.0,
    sodiumMg = 65.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 45.0),
    minerals = mapOf("Calcium (mg)" to 105.0, "Iron (mg)" to 0.8, "Potassium (mg)" to 252.0),
    source = "USDA SR28 NDB 11116, https://fdc.nal.usda.gov/download-datasets/",
)
