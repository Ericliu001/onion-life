package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val microwaveQuinoaCooked = Nutrition(
    name = "Microwave Quinoa, Cooked",
    state = "Cooked",
    foodState = "Quinoa, cooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 120.0,
    proteinGrams = 4.4,
    carbohydrateGrams = 21.3,
    sugarGrams = 0.87,
    fatGrams = 1.92,
    saturatedFatGrams = 0.231,
    fibreGrams = 2.8,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 17.0, "Iron (mg)" to 1.49, "Potassium (mg)" to 172.0),
    source = "USDA SR28 NDB 20137, https://fdc.nal.usda.gov/download-datasets/",
)
