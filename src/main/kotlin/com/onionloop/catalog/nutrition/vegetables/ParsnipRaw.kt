package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val parsnipRaw = Nutrition(
    name = "Parsnip, Raw",
    state = "Raw",
    foodState = "Parsnips, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 75.0,
    proteinGrams = 1.2,
    carbohydrateGrams = 17.99,
    sugarGrams = 4.8,
    fatGrams = 0.3,
    saturatedFatGrams = 0.05,
    fibreGrams = 4.9,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 17.0),
    minerals = mapOf("Calcium (mg)" to 36.0, "Iron (mg)" to 0.59, "Potassium (mg)" to 375.0),
    source = "USDA SR28 NDB 11298, https://fdc.nal.usda.gov/download-datasets/",
)
