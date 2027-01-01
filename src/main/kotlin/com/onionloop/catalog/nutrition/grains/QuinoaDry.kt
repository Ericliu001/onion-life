package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val quinoaDry = Nutrition(
    name = "Quinoa, Dry",
    state = "Dry",
    foodState = "Quinoa, uncooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 368.0,
    proteinGrams = 14.12,
    carbohydrateGrams = 64.16,
    sugarGrams = null,
    fatGrams = 6.07,
    saturatedFatGrams = 0.706,
    fibreGrams = 7.0,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf(),
    minerals = mapOf("Calcium (mg)" to 47.0, "Iron (mg)" to 4.57, "Potassium (mg)" to 563.0),
    source = "USDA SR28 NDB 20035, https://fdc.nal.usda.gov/download-datasets/",
)
