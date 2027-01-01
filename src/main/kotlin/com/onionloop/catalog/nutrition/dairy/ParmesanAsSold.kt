package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val parmesanAsSold = Nutrition(
    name = "Parmesan, As Sold",
    state = "As Sold",
    foodState = "Cheese, parmesan, hard",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 392.0,
    proteinGrams = 35.75,
    carbohydrateGrams = 3.22,
    sugarGrams = 0.8,
    fatGrams = 25.83,
    saturatedFatGrams = 16.41,
    fibreGrams = 0.0,
    sodiumMg = 1376.0,
    cholesterolMg = 68.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 1184.0, "Iron (mg)" to 0.82, "Potassium (mg)" to 92.0),
    source = "USDA SR28 NDB 01033, https://fdc.nal.usda.gov/download-datasets/",
)
