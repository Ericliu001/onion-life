package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val beefSteakRaw = Nutrition(
    name = "Beef Steak, Raw",
    state = "Raw",
    foodState = "Beef, top sirloin, steak, separable lean and fat, trimmed to 1/8\" fat, all grades, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 201.0,
    proteinGrams = 20.3,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 12.71,
    saturatedFatGrams = 5.127,
    fibreGrams = 0.0,
    sodiumMg = 52.0,
    cholesterolMg = 75.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 24.0, "Iron (mg)" to 1.48, "Potassium (mg)" to 315.0),
    source = "USDA SR28 NDB 13929, https://fdc.nal.usda.gov/download-datasets/",
)
