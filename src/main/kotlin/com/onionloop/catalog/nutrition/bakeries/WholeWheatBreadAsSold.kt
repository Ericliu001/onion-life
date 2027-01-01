package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val wholeWheatBreadAsSold = Nutrition(
    name = "Whole Wheat Bread, As Sold",
    state = "As Sold",
    foodState = "Bread, whole-wheat, commercially prepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 252.0,
    proteinGrams = 12.45,
    carbohydrateGrams = 42.71,
    sugarGrams = 4.34,
    fatGrams = 3.5,
    saturatedFatGrams = 0.722,
    fibreGrams = 6.0,
    sodiumMg = 455.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 161.0, "Iron (mg)" to 2.47, "Potassium (mg)" to 254.0),
    source = "USDA SR28 NDB 18075, https://fdc.nal.usda.gov/download-datasets/",
)
