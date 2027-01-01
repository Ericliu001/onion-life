package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tempehAsSold = Nutrition(
    name = "Tempeh, As Sold",
    state = "As Sold",
    foodState = "Tempeh",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 192.0,
    proteinGrams = 20.29,
    carbohydrateGrams = 7.64,
    sugarGrams = null,
    fatGrams = 10.8,
    saturatedFatGrams = 2.539,
    fibreGrams = null,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 111.0, "Iron (mg)" to 2.7, "Potassium (mg)" to 412.0),
    source = "USDA SR28 NDB 16114, https://fdc.nal.usda.gov/download-datasets/",
)
