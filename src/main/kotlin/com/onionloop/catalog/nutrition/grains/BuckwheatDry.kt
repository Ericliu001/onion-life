package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val buckwheatDry = Nutrition(
    name = "Buckwheat, Dry",
    state = "Dry",
    foodState = "Buckwheat",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 343.0,
    proteinGrams = 13.25,
    carbohydrateGrams = 71.5,
    sugarGrams = null,
    fatGrams = 3.4,
    saturatedFatGrams = 0.741,
    fibreGrams = 10.0,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 2.2, "Potassium (mg)" to 460.0),
    source = "USDA SR28 NDB 20008, https://fdc.nal.usda.gov/download-datasets/",
)
