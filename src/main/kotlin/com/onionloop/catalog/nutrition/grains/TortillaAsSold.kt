package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tortillaAsSold = Nutrition(
    name = "Tortilla, As Sold",
    state = "As Sold",
    foodState = "Tortillas, ready-to-bake or -fry, flour, shelf stable",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 297.0,
    proteinGrams = 8.01,
    carbohydrateGrams = 49.27,
    sugarGrams = 2.66,
    fatGrams = 7.58,
    saturatedFatGrams = 1.225,
    fibreGrams = 2.4,
    sodiumMg = 742.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 163.0, "Iron (mg)" to 3.32, "Potassium (mg)" to 133.0),
    source = "USDA SR28 NDB 18970, https://fdc.nal.usda.gov/download-datasets/",
)
