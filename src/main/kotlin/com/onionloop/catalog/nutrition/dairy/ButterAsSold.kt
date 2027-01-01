package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val butterAsSold = Nutrition(
    name = "Butter, As Sold",
    state = "As Sold",
    foodState = "Butter, salted",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 717.0,
    proteinGrams = 0.85,
    carbohydrateGrams = 0.06,
    sugarGrams = 0.06,
    fatGrams = 81.11,
    saturatedFatGrams = 51.368,
    fibreGrams = 0.0,
    sodiumMg = 643.0,
    cholesterolMg = 215.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 24.0, "Iron (mg)" to 0.02, "Potassium (mg)" to 24.0),
    source = "USDA SR28 NDB 01001, https://fdc.nal.usda.gov/download-datasets/",
)
