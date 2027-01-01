package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cashewsDry = Nutrition(
    name = "Cashews, Dry",
    state = "Dry",
    foodState = "Nuts, cashew nuts, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 553.0,
    proteinGrams = 18.22,
    carbohydrateGrams = 30.19,
    sugarGrams = 5.91,
    fatGrams = 43.85,
    saturatedFatGrams = 7.783,
    fibreGrams = 3.3,
    sodiumMg = 12.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.5),
    minerals = mapOf("Calcium (mg)" to 37.0, "Iron (mg)" to 6.68, "Potassium (mg)" to 660.0),
    source = "USDA SR28 NDB 12087, https://fdc.nal.usda.gov/download-datasets/",
)
