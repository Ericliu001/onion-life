package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pearlBarleyDry = Nutrition(
    name = "Pearl Barley, Dry",
    state = "Dry",
    foodState = "Barley, pearled, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 352.0,
    proteinGrams = 9.91,
    carbohydrateGrams = 77.72,
    sugarGrams = 0.8,
    fatGrams = 1.16,
    saturatedFatGrams = 0.244,
    fibreGrams = 15.6,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 29.0, "Iron (mg)" to 2.5, "Potassium (mg)" to 280.0),
    source = "USDA SR28 NDB 20005, https://fdc.nal.usda.gov/download-datasets/",
)
