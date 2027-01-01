package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedTomatoesAsSold = Nutrition(
    name = "Canned Tomatoes, As Sold",
    state = "As Sold",
    foodState = "Tomatoes, red, ripe, canned, packed in tomato juice",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 16.0,
    proteinGrams = 0.79,
    carbohydrateGrams = 3.47,
    sugarGrams = 2.55,
    fatGrams = 0.25,
    saturatedFatGrams = 0.034,
    fibreGrams = 1.9,
    sodiumMg = 115.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 12.6),
    minerals = mapOf("Calcium (mg)" to 33.0, "Iron (mg)" to 0.57, "Potassium (mg)" to 191.0),
    source = "USDA SR28 NDB 11531, https://fdc.nal.usda.gov/download-datasets/",
)
