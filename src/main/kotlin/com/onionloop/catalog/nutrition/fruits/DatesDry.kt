package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val datesDry = Nutrition(
    name = "Dates, Dry",
    state = "Dry",
    foodState = "Dates, deglet noor",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 282.0,
    proteinGrams = 2.45,
    carbohydrateGrams = 75.03,
    sugarGrams = 63.35,
    fatGrams = 0.39,
    saturatedFatGrams = 0.032,
    fibreGrams = 8.0,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.4),
    minerals = mapOf("Calcium (mg)" to 39.0, "Iron (mg)" to 1.02, "Potassium (mg)" to 656.0),
    source = "USDA SR28 NDB 09087, https://fdc.nal.usda.gov/download-datasets/",
)
