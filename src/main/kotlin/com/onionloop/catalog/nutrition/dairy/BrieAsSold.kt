package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val brieAsSold = Nutrition(
    name = "Brie, As Sold",
    state = "As Sold",
    foodState = "Cheese, brie",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 334.0,
    proteinGrams = 20.75,
    carbohydrateGrams = 0.45,
    sugarGrams = 0.45,
    fatGrams = 27.68,
    saturatedFatGrams = 17.41,
    fibreGrams = 0.0,
    sodiumMg = 629.0,
    cholesterolMg = 100.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 184.0, "Iron (mg)" to 0.5, "Potassium (mg)" to 152.0),
    source = "USDA SR28 NDB 01006, https://fdc.nal.usda.gov/download-datasets/",
)
