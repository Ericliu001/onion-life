package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val raisinsDry = Nutrition(
    name = "Raisins, Dry",
    state = "Dry",
    foodState = "Raisins, seedless",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 299.0,
    proteinGrams = 3.07,
    carbohydrateGrams = 79.18,
    sugarGrams = 59.19,
    fatGrams = 0.46,
    saturatedFatGrams = 0.058,
    fibreGrams = 3.7,
    sodiumMg = 11.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.3),
    minerals = mapOf("Calcium (mg)" to 50.0, "Iron (mg)" to 1.88, "Potassium (mg)" to 749.0),
    source = "USDA SR28 NDB 09298, https://fdc.nal.usda.gov/download-datasets/",
)
