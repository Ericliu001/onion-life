package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sweetPotatoRaw = Nutrition(
    name = "Sweet Potato, Raw",
    state = "Raw",
    foodState = "Sweet potato, raw, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 86.0,
    proteinGrams = 1.57,
    carbohydrateGrams = 20.12,
    sugarGrams = 4.18,
    fatGrams = 0.05,
    saturatedFatGrams = 0.018,
    fibreGrams = 3.0,
    sodiumMg = 55.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.4),
    minerals = mapOf("Calcium (mg)" to 30.0, "Iron (mg)" to 0.61, "Potassium (mg)" to 337.0),
    source = "USDA SR28 NDB 11507, https://fdc.nal.usda.gov/download-datasets/",
)
