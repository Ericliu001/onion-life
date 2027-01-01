package com.onionloop.catalog.nutrition.acidulants

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val appleCiderVinegarAsSold = Nutrition(
    name = "Apple Cider Vinegar, As Sold",
    state = "As Sold",
    foodState = "Vinegar, cider",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 21.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.93,
    sugarGrams = 0.4,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 7.0, "Iron (mg)" to 0.2, "Potassium (mg)" to 73.0),
    source = "USDA SR28 NDB 02048, https://fdc.nal.usda.gov/download-datasets/",
)
