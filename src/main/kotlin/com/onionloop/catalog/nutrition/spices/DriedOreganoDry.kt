package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val driedOreganoDry = Nutrition(
    name = "Dried Oregano, Dry",
    state = "Dry",
    foodState = "Spices, oregano, dried",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 265.0,
    proteinGrams = 9.0,
    carbohydrateGrams = 68.92,
    sugarGrams = 4.09,
    fatGrams = 4.28,
    saturatedFatGrams = 1.551,
    fibreGrams = 42.5,
    sodiumMg = 25.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.3),
    minerals = mapOf("Calcium (mg)" to 1597.0, "Iron (mg)" to 36.8, "Potassium (mg)" to 1260.0),
    source = "USDA SR28 NDB 02027, https://fdc.nal.usda.gov/download-datasets/",
)
