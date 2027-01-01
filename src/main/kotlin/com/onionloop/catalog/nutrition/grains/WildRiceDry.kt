package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val wildRiceDry = Nutrition(
    name = "Wild Rice, Dry",
    state = "Dry",
    foodState = "Wild rice, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 357.0,
    proteinGrams = 14.73,
    carbohydrateGrams = 74.9,
    sugarGrams = 2.5,
    fatGrams = 1.08,
    saturatedFatGrams = 0.156,
    fibreGrams = 6.2,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 21.0, "Iron (mg)" to 1.96, "Potassium (mg)" to 427.0),
    source = "USDA SR28 NDB 20088, https://fdc.nal.usda.gov/download-datasets/",
)
