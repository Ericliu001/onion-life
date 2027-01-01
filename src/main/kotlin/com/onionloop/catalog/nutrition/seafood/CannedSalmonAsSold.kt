package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedSalmonAsSold = Nutrition(
    name = "Canned Salmon, As Sold",
    state = "As Sold",
    foodState = "Fish, salmon, pink, canned, without salt, solids with bone and liquid",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 139.0,
    proteinGrams = 19.78,
    carbohydrateGrams = 0.0,
    sugarGrams = null,
    fatGrams = 6.05,
    saturatedFatGrams = 1.535,
    fibreGrams = 0.0,
    sodiumMg = 75.0,
    cholesterolMg = 55.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 213.0, "Iron (mg)" to 0.84, "Potassium (mg)" to 326.0),
    source = "USDA SR28 NDB 15181, https://fdc.nal.usda.gov/download-datasets/",
)
