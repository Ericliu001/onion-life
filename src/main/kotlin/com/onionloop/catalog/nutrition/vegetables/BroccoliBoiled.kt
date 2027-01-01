package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val broccoliBoiled = Nutrition(
    name = "Broccoli, Boiled",
    state = "Boiled",
    foodState = "Broccoli, cooked, boiled, drained, without salt",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 35.0,
    proteinGrams = 2.38,
    carbohydrateGrams = 7.18,
    sugarGrams = 1.39,
    fatGrams = 0.41,
    saturatedFatGrams = 0.079,
    fibreGrams = 3.3,
    sodiumMg = 41.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 64.9),
    minerals = mapOf("Calcium (mg)" to 40.0, "Iron (mg)" to 0.67, "Potassium (mg)" to 293.0),
    source = "USDA SR28 NDB 11091, https://fdc.nal.usda.gov/download-datasets/",
)
