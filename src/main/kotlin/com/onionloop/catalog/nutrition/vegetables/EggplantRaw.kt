package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val eggplantRaw = Nutrition(
    name = "Eggplant, Raw",
    state = "Raw",
    foodState = "Eggplant, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 25.0,
    proteinGrams = 0.98,
    carbohydrateGrams = 5.88,
    sugarGrams = 3.53,
    fatGrams = 0.18,
    saturatedFatGrams = 0.034,
    fibreGrams = 3.0,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.2),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.23, "Potassium (mg)" to 229.0),
    source = "USDA SR28 NDB 11209, https://fdc.nal.usda.gov/download-datasets/",
)
