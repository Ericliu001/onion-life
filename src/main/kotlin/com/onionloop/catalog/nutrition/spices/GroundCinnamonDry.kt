package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val groundCinnamonDry = Nutrition(
    name = "Ground Cinnamon, Dry",
    state = "Dry",
    foodState = "Spices, cinnamon, ground",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 247.0,
    proteinGrams = 3.99,
    carbohydrateGrams = 80.59,
    sugarGrams = 2.17,
    fatGrams = 1.24,
    saturatedFatGrams = 0.345,
    fibreGrams = 53.1,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.8),
    minerals = mapOf("Calcium (mg)" to 1002.0, "Iron (mg)" to 8.32, "Potassium (mg)" to 431.0),
    source = "USDA SR28 NDB 02010, https://fdc.nal.usda.gov/download-datasets/",
)
