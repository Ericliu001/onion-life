package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val porkChopRaw = Nutrition(
    name = "Pork Chop, Raw",
    state = "Raw",
    foodState = "Pork, fresh, loin, top loin (chops), boneless, separable lean and fat, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 155.0,
    proteinGrams = 21.55,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 6.94,
    saturatedFatGrams = 2.45,
    fibreGrams = 0.0,
    sodiumMg = 48.0,
    cholesterolMg = 67.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 7.0, "Iron (mg)" to 0.5, "Potassium (mg)" to 373.0),
    source = "USDA SR28 NDB 10062, https://fdc.nal.usda.gov/download-datasets/",
)
