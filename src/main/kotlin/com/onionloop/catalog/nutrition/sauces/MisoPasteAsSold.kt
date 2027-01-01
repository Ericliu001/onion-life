package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val misoPasteAsSold = Nutrition(
    name = "Miso Paste, As Sold",
    state = "As Sold",
    foodState = "Miso",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 198.0,
    proteinGrams = 12.79,
    carbohydrateGrams = 25.37,
    sugarGrams = 6.2,
    fatGrams = 6.01,
    saturatedFatGrams = 1.025,
    fibreGrams = 5.4,
    sodiumMg = 3728.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 57.0, "Iron (mg)" to 2.49, "Potassium (mg)" to 210.0),
    source = "USDA SR28 NDB 16112, https://fdc.nal.usda.gov/download-datasets/",
)
