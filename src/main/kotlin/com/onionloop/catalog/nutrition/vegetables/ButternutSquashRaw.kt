package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val butternutSquashRaw = Nutrition(
    name = "Butternut Squash, Raw",
    state = "Raw",
    foodState = "Squash, winter, butternut, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 45.0,
    proteinGrams = 1.0,
    carbohydrateGrams = 11.69,
    sugarGrams = 2.2,
    fatGrams = 0.1,
    saturatedFatGrams = 0.021,
    fibreGrams = 2.0,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 21.0),
    minerals = mapOf("Calcium (mg)" to 48.0, "Iron (mg)" to 0.7, "Potassium (mg)" to 352.0),
    source = "USDA SR28 NDB 11485, https://fdc.nal.usda.gov/download-datasets/",
)
