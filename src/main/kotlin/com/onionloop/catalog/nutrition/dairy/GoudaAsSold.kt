package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val goudaAsSold = Nutrition(
    name = "Gouda, As Sold",
    state = "As Sold",
    foodState = "Cheese, gouda",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 356.0,
    proteinGrams = 24.94,
    carbohydrateGrams = 2.22,
    sugarGrams = 2.22,
    fatGrams = 27.44,
    saturatedFatGrams = 17.614,
    fibreGrams = 0.0,
    sodiumMg = 819.0,
    cholesterolMg = 114.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 700.0, "Iron (mg)" to 0.24, "Potassium (mg)" to 121.0),
    source = "USDA SR28 NDB 01022, https://fdc.nal.usda.gov/download-datasets/",
)
