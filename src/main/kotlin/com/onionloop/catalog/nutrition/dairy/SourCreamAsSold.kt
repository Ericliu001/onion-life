package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sourCreamAsSold = Nutrition(
    name = "Sour Cream, As Sold",
    state = "As Sold",
    foodState = "Cream, sour, cultured",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 198.0,
    proteinGrams = 2.44,
    carbohydrateGrams = 4.63,
    sugarGrams = 3.41,
    fatGrams = 19.35,
    saturatedFatGrams = 10.14,
    fibreGrams = 0.0,
    sodiumMg = 31.0,
    cholesterolMg = 59.0,
    vitamins = mapOf("C (mg)" to 0.9),
    minerals = mapOf("Calcium (mg)" to 101.0, "Iron (mg)" to 0.07, "Potassium (mg)" to 125.0),
    source = "USDA SR28 NDB 01056, https://fdc.nal.usda.gov/download-datasets/",
)
