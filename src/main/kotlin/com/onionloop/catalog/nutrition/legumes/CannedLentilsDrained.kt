package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedLentilsDrained = Nutrition(
    name = "Canned Lentils, Drained",
    state = "Drained",
    foodState = "Lentils, mature seeds, cooked, boiled, without salt",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 116.0,
    proteinGrams = 9.02,
    carbohydrateGrams = 20.13,
    sugarGrams = 1.8,
    fatGrams = 0.38,
    saturatedFatGrams = 0.053,
    fibreGrams = 7.9,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.5),
    minerals = mapOf("Calcium (mg)" to 19.0, "Iron (mg)" to 3.33, "Potassium (mg)" to 369.0),
    source = "USDA SR28 NDB 16070, https://fdc.nal.usda.gov/download-datasets/",
)
