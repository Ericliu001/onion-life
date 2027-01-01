package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pankoDry = Nutrition(
    name = "Panko, Dry",
    state = "Dry",
    foodState = "Bread crumbs, dry, grated, plain",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 395.0,
    proteinGrams = 13.35,
    carbohydrateGrams = 71.98,
    sugarGrams = 6.2,
    fatGrams = 5.3,
    saturatedFatGrams = 1.203,
    fibreGrams = 4.5,
    sodiumMg = 732.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 183.0, "Iron (mg)" to 4.83, "Potassium (mg)" to 196.0),
    source = "USDA SR28 NDB 18079, https://fdc.nal.usda.gov/download-datasets/",
)
