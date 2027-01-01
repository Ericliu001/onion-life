package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val potatoRaw = Nutrition(
    name = "Potato, Raw",
    state = "Raw",
    foodState = "Potatoes, flesh and skin, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 77.0,
    proteinGrams = 2.05,
    carbohydrateGrams = 17.49,
    sugarGrams = 0.82,
    fatGrams = 0.09,
    saturatedFatGrams = 0.025,
    fibreGrams = 2.1,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 19.7),
    minerals = mapOf("Calcium (mg)" to 12.0, "Iron (mg)" to 0.81, "Potassium (mg)" to 425.0),
    source = "USDA SR28 NDB 11352, https://fdc.nal.usda.gov/download-datasets/",
)
