package com.onionloop.catalog.nutrition.spices

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val curryPowderDry = Nutrition(
    name = "Curry Powder, Dry",
    state = "Dry",
    foodState = "Spices, curry powder",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 325.0,
    proteinGrams = 14.29,
    carbohydrateGrams = 55.83,
    sugarGrams = 2.76,
    fatGrams = 14.01,
    saturatedFatGrams = 1.648,
    fibreGrams = 53.2,
    sodiumMg = 52.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.7),
    minerals = mapOf("Calcium (mg)" to 525.0, "Iron (mg)" to 19.1, "Potassium (mg)" to 1170.0),
    source = "USDA SR28 NDB 02015, https://fdc.nal.usda.gov/download-datasets/",
)
