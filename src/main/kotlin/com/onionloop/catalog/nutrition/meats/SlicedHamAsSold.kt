package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val slicedHamAsSold = Nutrition(
    name = "Sliced Ham, As Sold",
    state = "As Sold",
    foodState = "Ham, sliced, regular (approximately 11% fat)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 163.0,
    proteinGrams = 16.6,
    carbohydrateGrams = 3.83,
    sugarGrams = 0.0,
    fatGrams = 8.6,
    saturatedFatGrams = 2.936,
    fibreGrams = 1.3,
    sodiumMg = 1143.0,
    cholesterolMg = 57.0,
    vitamins = mapOf("C (mg)" to 4.0),
    minerals = mapOf("Calcium (mg)" to 24.0, "Iron (mg)" to 1.02, "Potassium (mg)" to 287.0),
    source = "USDA SR28 NDB 07029, https://fdc.nal.usda.gov/download-datasets/",
)
