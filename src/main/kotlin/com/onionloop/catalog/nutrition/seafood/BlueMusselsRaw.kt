package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val blueMusselsRaw = Nutrition(
    name = "Blue Mussels, Raw",
    state = "Raw",
    foodState = "Mollusks, mussel, blue, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 86.0,
    proteinGrams = 11.9,
    carbohydrateGrams = 3.69,
    sugarGrams = 0.0,
    fatGrams = 2.24,
    saturatedFatGrams = 0.425,
    fibreGrams = 0.0,
    sodiumMg = 286.0,
    cholesterolMg = 28.0,
    vitamins = mapOf("C (mg)" to 8.0),
    minerals = mapOf("Calcium (mg)" to 26.0, "Iron (mg)" to 3.95, "Potassium (mg)" to 320.0),
    source = "USDA SR28 NDB 15164, https://fdc.nal.usda.gov/download-datasets/",
)
