package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bellPepperRaw = Nutrition(
    name = "Bell Pepper, Raw",
    state = "Raw",
    foodState = "Peppers, sweet, red, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 31.0,
    proteinGrams = 0.99,
    carbohydrateGrams = 6.03,
    sugarGrams = 4.2,
    fatGrams = 0.3,
    saturatedFatGrams = 0.027,
    fibreGrams = 2.1,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 127.7),
    minerals = mapOf("Calcium (mg)" to 7.0, "Iron (mg)" to 0.43, "Potassium (mg)" to 211.0),
    source = "USDA SR28 NDB 11821, https://fdc.nal.usda.gov/download-datasets/",
)
