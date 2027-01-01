package com.onionloop.catalog.nutrition.cookingfats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sesameOilAsSold = Nutrition(
    name = "Sesame Oil, As Sold",
    state = "As Sold",
    foodState = "Oil, sesame, salad or cooking",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 884.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 100.0,
    saturatedFatGrams = 14.2,
    fibreGrams = 0.0,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 0.0, "Iron (mg)" to 0.0, "Potassium (mg)" to 0.0),
    source = "USDA SR28 NDB 04058, https://fdc.nal.usda.gov/download-datasets/",
)
