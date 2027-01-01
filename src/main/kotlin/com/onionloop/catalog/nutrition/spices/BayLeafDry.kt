package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bayLeafDry = Nutrition(
    name = "Bay Leaf, Dry",
    state = "Dry",
    foodState = "Spices, bay leaf",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 313.0,
    proteinGrams = 7.61,
    carbohydrateGrams = 74.97,
    sugarGrams = null,
    fatGrams = 8.36,
    saturatedFatGrams = 2.28,
    fibreGrams = 26.3,
    sodiumMg = 23.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 46.5),
    minerals = mapOf("Calcium (mg)" to 834.0, "Iron (mg)" to 43.0, "Potassium (mg)" to 529.0),
    source = "USDA SR28 NDB 02004, https://fdc.nal.usda.gov/download-datasets/",
)
