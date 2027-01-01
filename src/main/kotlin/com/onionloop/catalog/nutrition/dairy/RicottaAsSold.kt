package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val ricottaAsSold = Nutrition(
    name = "Ricotta, As Sold",
    state = "As Sold",
    foodState = "Cheese, ricotta, whole milk",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 174.0,
    proteinGrams = 11.26,
    carbohydrateGrams = 3.04,
    sugarGrams = 0.27,
    fatGrams = 12.98,
    saturatedFatGrams = 8.295,
    fibreGrams = 0.0,
    sodiumMg = 84.0,
    cholesterolMg = 51.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 207.0, "Iron (mg)" to 0.38, "Potassium (mg)" to 105.0),
    source = "USDA SR28 NDB 01036, https://fdc.nal.usda.gov/download-datasets/",
)
