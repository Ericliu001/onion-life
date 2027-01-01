package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val celeryRaw = Nutrition(
    name = "Celery, Raw",
    state = "Raw",
    foodState = "Celery, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 16.0,
    proteinGrams = 0.69,
    carbohydrateGrams = 2.97,
    sugarGrams = 1.34,
    fatGrams = 0.17,
    saturatedFatGrams = 0.042,
    fibreGrams = 1.6,
    sodiumMg = 80.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 3.1),
    minerals = mapOf("Calcium (mg)" to 40.0, "Iron (mg)" to 0.2, "Potassium (mg)" to 260.0),
    source = "USDA SR28 NDB 11143, https://fdc.nal.usda.gov/download-datasets/",
)
