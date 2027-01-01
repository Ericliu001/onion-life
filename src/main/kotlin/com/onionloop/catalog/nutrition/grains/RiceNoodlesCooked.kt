package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val riceNoodlesCooked = Nutrition(
    name = "Rice Noodles, Cooked",
    state = "Cooked",
    foodState = "Rice noodles, cooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 108.0,
    proteinGrams = 1.79,
    carbohydrateGrams = 24.01,
    sugarGrams = 0.03,
    fatGrams = 0.2,
    saturatedFatGrams = 0.023,
    fibreGrams = 1.0,
    sodiumMg = 19.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 4.0, "Iron (mg)" to 0.14, "Potassium (mg)" to 4.0),
    source = "USDA SR28 NDB 20134, https://fdc.nal.usda.gov/download-datasets/",
)
