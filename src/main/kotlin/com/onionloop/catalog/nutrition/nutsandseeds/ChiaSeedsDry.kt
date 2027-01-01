package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val chiaSeedsDry = Nutrition(
    name = "Chia Seeds, Dry",
    state = "Dry",
    foodState = "Seeds, chia seeds, dried",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 486.0,
    proteinGrams = 16.54,
    carbohydrateGrams = 42.12,
    sugarGrams = null,
    fatGrams = 30.74,
    saturatedFatGrams = 3.33,
    fibreGrams = 34.4,
    sodiumMg = 16.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.6),
    minerals = mapOf("Calcium (mg)" to 631.0, "Iron (mg)" to 7.72, "Potassium (mg)" to 407.0),
    source = "USDA SR28 NDB 12006, https://fdc.nal.usda.gov/download-datasets/",
)
