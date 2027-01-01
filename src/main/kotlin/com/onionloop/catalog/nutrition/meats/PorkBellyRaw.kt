package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val porkBellyRaw = Nutrition(
    name = "Pork Belly, Raw",
    state = "Raw",
    foodState = "Pork, fresh, belly, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 518.0,
    proteinGrams = 9.34,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 53.01,
    saturatedFatGrams = 19.33,
    fibreGrams = 0.0,
    sodiumMg = 32.0,
    cholesterolMg = 72.0,
    vitamins = mapOf("C (mg)" to 0.3),
    minerals = mapOf("Calcium (mg)" to 5.0, "Iron (mg)" to 0.52, "Potassium (mg)" to 185.0),
    source = "USDA SR28 NDB 10005, https://fdc.nal.usda.gov/download-datasets/",
)
