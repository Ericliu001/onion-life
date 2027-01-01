package com.onionloop.catalog.nutrition.cookingfats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val oliveOilAsSold = Nutrition(
    name = "Olive Oil, As Sold",
    state = "As Sold",
    foodState = "Oil, olive, salad or cooking",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 884.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 100.0,
    saturatedFatGrams = 13.808,
    fibreGrams = 0.0,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 1.0, "Iron (mg)" to 0.56, "Potassium (mg)" to 1.0),
    source = "USDA SR28 NDB 04053, https://fdc.nal.usda.gov/download-datasets/",
)
