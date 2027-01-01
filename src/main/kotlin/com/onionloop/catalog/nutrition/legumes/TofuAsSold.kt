package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tofuAsSold = Nutrition(
    name = "Tofu, As Sold",
    state = "As Sold",
    foodState = "Tofu, raw, firm, prepared with calcium sulfate",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 144.0,
    proteinGrams = 17.27,
    carbohydrateGrams = 2.78,
    sugarGrams = null,
    fatGrams = 8.72,
    saturatedFatGrams = 1.261,
    fibreGrams = 2.3,
    sodiumMg = 14.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.2),
    minerals = mapOf("Calcium (mg)" to 683.0, "Iron (mg)" to 2.66, "Potassium (mg)" to 237.0),
    source = "USDA SR28 NDB 16426, https://fdc.nal.usda.gov/download-datasets/",
)
