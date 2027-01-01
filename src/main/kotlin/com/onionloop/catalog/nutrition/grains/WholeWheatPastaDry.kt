package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val wholeWheatPastaDry = Nutrition(
    name = "Whole Wheat Pasta, Dry",
    state = "Dry",
    foodState = "Pasta, whole-wheat, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 352.0,
    proteinGrams = 13.87,
    carbohydrateGrams = 73.37,
    sugarGrams = 2.74,
    fatGrams = 2.93,
    saturatedFatGrams = 0.428,
    fibreGrams = 9.2,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf(),
    minerals = mapOf("Calcium (mg)" to 29.0, "Iron (mg)" to 3.62, "Potassium (mg)" to 434.0),
    source = "USDA SR28 NDB 20124, https://fdc.nal.usda.gov/download-datasets/",
)
