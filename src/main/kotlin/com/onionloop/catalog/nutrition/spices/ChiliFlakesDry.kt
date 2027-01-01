package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chiliFlakesDry = Nutrition(
    name = "Chili Flakes, Dry",
    state = "Dry",
    foodState = "Spices, pepper, red or cayenne",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 318.0,
    proteinGrams = 12.01,
    carbohydrateGrams = 56.63,
    sugarGrams = 10.34,
    fatGrams = 17.27,
    saturatedFatGrams = 3.26,
    fibreGrams = 27.2,
    sodiumMg = 30.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 76.4),
    minerals = mapOf("Calcium (mg)" to 148.0, "Iron (mg)" to 7.8, "Potassium (mg)" to 2014.0),
    source = "USDA SR28 NDB 02031, https://fdc.nal.usda.gov/download-datasets/",
)
