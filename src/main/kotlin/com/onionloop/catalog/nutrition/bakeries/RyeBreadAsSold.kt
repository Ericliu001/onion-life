package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val ryeBreadAsSold = Nutrition(
    name = "Rye Bread, As Sold",
    state = "As Sold",
    foodState = "Bread, rye",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 259.0,
    proteinGrams = 8.5,
    carbohydrateGrams = 48.3,
    sugarGrams = 3.85,
    fatGrams = 3.3,
    saturatedFatGrams = 0.626,
    fibreGrams = 5.8,
    sodiumMg = 603.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.4),
    minerals = mapOf("Calcium (mg)" to 73.0, "Iron (mg)" to 2.83, "Potassium (mg)" to 166.0),
    source = "USDA SR28 NDB 18060, https://fdc.nal.usda.gov/download-datasets/",
)
