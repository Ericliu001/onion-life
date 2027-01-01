package com.onionloop.catalog.nutrition.leaveningagents

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bakingPowderDry = Nutrition(
    name = "Baking Powder, Dry",
    state = "Dry",
    foodState = "Leavening agents, baking powder, double-acting, straight phosphate",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 51.0,
    proteinGrams = 0.1,
    carbohydrateGrams = 24.1,
    sugarGrams = 0.0,
    fatGrams = 0.0,
    saturatedFatGrams = 0.0,
    fibreGrams = 0.2,
    sodiumMg = 7893.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 7364.0, "Iron (mg)" to 11.27, "Potassium (mg)" to 5.0),
    source = "USDA SR28 NDB 18370, https://fdc.nal.usda.gov/download-datasets/",
)
