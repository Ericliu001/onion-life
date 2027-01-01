package com.onionloop.catalog.nutrition.leaveningagents

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bakingSodaDry = Nutrition(
    name = "Baking Soda, Dry",
    state = "Dry",
    foodState = "Leavening agents, baking soda",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 0.0,
    proteinGrams = 0.0,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.0,
    sodiumMg = 27360.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 0.0, "Iron (mg)" to 0.0, "Potassium (mg)" to 0.0),
    source = "USDA SR28 NDB 18372, https://fdc.nal.usda.gov/download-datasets/",
)
