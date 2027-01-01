package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundCuminDry = Nutrition(
    name = "Ground Cumin, Dry",
    state = "Dry",
    foodState = "Spices, cumin seed",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 375.0,
    proteinGrams = 17.81,
    carbohydrateGrams = 44.24,
    sugarGrams = 2.25,
    fatGrams = 22.27,
    saturatedFatGrams = 1.535,
    fibreGrams = 10.5,
    sodiumMg = 168.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 7.7),
    minerals = mapOf("Calcium (mg)" to 931.0, "Iron (mg)" to 66.36, "Potassium (mg)" to 1788.0),
    source = "USDA SR28 NDB 02014, https://fdc.nal.usda.gov/download-datasets/",
)
