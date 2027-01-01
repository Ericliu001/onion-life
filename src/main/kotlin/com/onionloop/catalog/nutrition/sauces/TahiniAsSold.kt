package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tahiniAsSold = Nutrition(
    name = "Tahini, As Sold",
    state = "As Sold",
    foodState = "Seeds, sesame butter, tahini, type of kernels unspecified",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 592.0,
    proteinGrams = 17.4,
    carbohydrateGrams = 21.5,
    sugarGrams = null,
    fatGrams = 53.01,
    saturatedFatGrams = 7.423,
    fibreGrams = 4.7,
    sodiumMg = 35.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.2),
    minerals = mapOf("Calcium (mg)" to 141.0, "Iron (mg)" to 4.42, "Potassium (mg)" to 459.0),
    source = "USDA SR28 NDB 12698, https://fdc.nal.usda.gov/download-datasets/",
)
