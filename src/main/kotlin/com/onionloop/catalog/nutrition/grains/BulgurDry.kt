package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bulgurDry = Nutrition(
    name = "Bulgur, Dry",
    state = "Dry",
    foodState = "Bulgur, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 342.0,
    proteinGrams = 12.29,
    carbohydrateGrams = 75.87,
    sugarGrams = 0.41,
    fatGrams = 1.33,
    saturatedFatGrams = 0.232,
    fibreGrams = 12.5,
    sodiumMg = 17.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 2.46, "Potassium (mg)" to 410.0),
    source = "USDA SR28 NDB 20012, https://fdc.nal.usda.gov/download-datasets/",
)
