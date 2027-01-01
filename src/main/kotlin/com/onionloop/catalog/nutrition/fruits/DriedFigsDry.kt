package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val driedFigsDry = Nutrition(
    name = "Dried Figs, Dry",
    state = "Dry",
    foodState = "Figs, dried, uncooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 249.0,
    proteinGrams = 3.3,
    carbohydrateGrams = 63.87,
    sugarGrams = 47.92,
    fatGrams = 0.93,
    saturatedFatGrams = 0.144,
    fibreGrams = 9.8,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.2),
    minerals = mapOf("Calcium (mg)" to 162.0, "Iron (mg)" to 2.03, "Potassium (mg)" to 680.0),
    source = "USDA SR28 NDB 09094, https://fdc.nal.usda.gov/download-datasets/",
)
