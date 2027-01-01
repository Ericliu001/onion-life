package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val breadAsSold = Nutrition(
    name = "Bread, As Sold",
    state = "As Sold",
    foodState = "Bread, white, commercially prepared (includes soft bread crumbs)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 266.0,
    proteinGrams = 8.85,
    carbohydrateGrams = 49.42,
    sugarGrams = 5.67,
    fatGrams = 3.33,
    saturatedFatGrams = 0.698,
    fibreGrams = 2.7,
    sodiumMg = 490.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 144.0, "Iron (mg)" to 3.61, "Potassium (mg)" to 126.0),
    source = "USDA SR28 NDB 18069, https://fdc.nal.usda.gov/download-datasets/",
)
