package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val grapefruitRaw = Nutrition(
    name = "Grapefruit, Raw",
    state = "Raw",
    foodState = "Grapefruit, raw, pink and red, all areas",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 42.0,
    proteinGrams = 0.77,
    carbohydrateGrams = 10.66,
    sugarGrams = 6.89,
    fatGrams = 0.14,
    saturatedFatGrams = 0.021,
    fibreGrams = 1.6,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 31.2),
    minerals = mapOf("Calcium (mg)" to 22.0, "Iron (mg)" to 0.08, "Potassium (mg)" to 135.0),
    source = "USDA SR28 NDB 09112, https://fdc.nal.usda.gov/download-datasets/",
)
