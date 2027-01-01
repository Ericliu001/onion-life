package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val baconRaw = Nutrition(
    name = "Bacon, Raw",
    state = "Raw",
    foodState = "Pork, cured, bacon, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 417.0,
    proteinGrams = 12.62,
    carbohydrateGrams = 1.28,
    sugarGrams = 1.0,
    fatGrams = 39.69,
    saturatedFatGrams = 13.296,
    fibreGrams = 0.0,
    sodiumMg = 662.0,
    cholesterolMg = 66.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 5.0, "Iron (mg)" to 0.41, "Potassium (mg)" to 198.0),
    source = "USDA SR28 NDB 10123, https://fdc.nal.usda.gov/download-datasets/",
)
