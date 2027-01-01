package com.onionloop.catalog.nutrition.liquids

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val coconutMilkAsSold = Nutrition(
    name = "Coconut Milk, As Sold",
    state = "As Sold",
    foodState = "Nuts, coconut milk, canned (liquid expressed from grated meat and water)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 197.0,
    proteinGrams = 2.02,
    carbohydrateGrams = 2.81,
    sugarGrams = null,
    fatGrams = 21.33,
    saturatedFatGrams = 18.915,
    fibreGrams = null,
    sodiumMg = 13.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.0),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 3.3, "Potassium (mg)" to 220.0),
    source = "USDA SR28 NDB 12118, https://fdc.nal.usda.gov/download-datasets/",
)
