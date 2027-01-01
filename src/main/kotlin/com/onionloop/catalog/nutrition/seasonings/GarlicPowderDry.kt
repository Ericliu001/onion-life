package com.onionloop.catalog.nutrition.seasonings

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val garlicPowderDry = Nutrition(
    name = "Garlic Powder, Dry",
    state = "Dry",
    foodState = "Spices, garlic powder",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 331.0,
    proteinGrams = 16.55,
    carbohydrateGrams = 72.73,
    sugarGrams = 2.43,
    fatGrams = 0.73,
    saturatedFatGrams = 0.249,
    fibreGrams = 9.0,
    sodiumMg = 60.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.2),
    minerals = mapOf("Calcium (mg)" to 79.0, "Iron (mg)" to 5.65, "Potassium (mg)" to 1193.0),
    source = "USDA SR28 NDB 02020, https://fdc.nal.usda.gov/download-datasets/",
)
