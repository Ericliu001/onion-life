package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cauliflowerRaw = Nutrition(
    name = "Cauliflower, Raw",
    state = "Raw",
    foodState = "Cauliflower, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 25.0,
    proteinGrams = 1.92,
    carbohydrateGrams = 4.97,
    sugarGrams = 1.91,
    fatGrams = 0.28,
    saturatedFatGrams = 0.13,
    fibreGrams = 2.0,
    sodiumMg = 30.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 48.2),
    minerals = mapOf("Calcium (mg)" to 22.0, "Iron (mg)" to 0.42, "Potassium (mg)" to 299.0),
    source = "USDA SR28 NDB 11135, https://fdc.nal.usda.gov/download-datasets/",
)
