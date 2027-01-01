package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val paprikaDry = Nutrition(
    name = "Paprika, Dry",
    state = "Dry",
    foodState = "Spices, paprika",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 282.0,
    proteinGrams = 14.14,
    carbohydrateGrams = 53.99,
    sugarGrams = 10.34,
    fatGrams = 12.89,
    saturatedFatGrams = 2.14,
    fibreGrams = 34.9,
    sodiumMg = 68.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.9),
    minerals = mapOf("Calcium (mg)" to 229.0, "Iron (mg)" to 21.14, "Potassium (mg)" to 2280.0),
    source = "USDA SR28 NDB 02028, https://fdc.nal.usda.gov/download-datasets/",
)
