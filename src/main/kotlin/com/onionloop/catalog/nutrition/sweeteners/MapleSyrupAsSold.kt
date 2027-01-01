package com.onionloop.catalog.nutrition.sweeteners

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mapleSyrupAsSold = Nutrition(
    name = "Maple Syrup, As Sold",
    state = "As Sold",
    foodState = "Syrups, maple",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 260.0,
    proteinGrams = 0.04,
    carbohydrateGrams = 67.04,
    sugarGrams = 60.46,
    fatGrams = 0.06,
    saturatedFatGrams = 0.007,
    fibreGrams = 0.0,
    sodiumMg = 12.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 102.0, "Iron (mg)" to 0.11, "Potassium (mg)" to 212.0),
    source = "USDA SR28 NDB 19353, https://fdc.nal.usda.gov/download-datasets/",
)
