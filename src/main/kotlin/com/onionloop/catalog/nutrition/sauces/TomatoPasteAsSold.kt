package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tomatoPasteAsSold = Nutrition(
    name = "Tomato Paste, As Sold",
    state = "As Sold",
    foodState = "Tomato products, canned, paste, without salt added",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 82.0,
    proteinGrams = 4.32,
    carbohydrateGrams = 18.91,
    sugarGrams = 12.18,
    fatGrams = 0.47,
    saturatedFatGrams = 0.1,
    fibreGrams = 4.1,
    sodiumMg = 59.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 21.9),
    minerals = mapOf("Calcium (mg)" to 36.0, "Iron (mg)" to 2.98, "Potassium (mg)" to 1014.0),
    source = "USDA SR28 NDB 11546, https://fdc.nal.usda.gov/download-datasets/",
)
