package com.onionloop.catalog.nutrition.plantmilks

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val soyMilkAsSold = Nutrition(
    name = "Soy Milk, As Sold",
    state = "As Sold",
    foodState = "Soymilk, original and vanilla, with added calcium, vitamins A and D",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 43.0,
    proteinGrams = 2.6,
    carbohydrateGrams = 4.92,
    sugarGrams = 3.65,
    fatGrams = 1.47,
    saturatedFatGrams = 0.205,
    fibreGrams = 0.2,
    sodiumMg = 47.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 123.0, "Iron (mg)" to 0.42, "Potassium (mg)" to 122.0),
    source = "USDA SR28 NDB 16139, https://fdc.nal.usda.gov/download-datasets/",
)
