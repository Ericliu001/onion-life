package com.onionloop.catalog.nutrition.acidulants

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val whiteVinegarAsSold = Nutrition(
    name = "White Vinegar, As Sold",
    state = "As Sold",
    foodState = "Vinegar, distilled",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 18.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.04,
    sugarGrams = 0.04,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.03, "Potassium (mg)" to 2.0),
    source = "USDA SR28 NDB 02053, https://fdc.nal.usda.gov/download-datasets/",
)
