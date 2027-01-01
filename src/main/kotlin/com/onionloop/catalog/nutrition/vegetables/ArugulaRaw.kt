package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val arugulaRaw = Nutrition(
    name = "Arugula, Raw",
    state = "Raw",
    foodState = "Arugula, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 25.0,
    proteinGrams = 2.58,
    carbohydrateGrams = 3.65,
    sugarGrams = 2.05,
    fatGrams = 0.66,
    saturatedFatGrams = 0.086,
    fibreGrams = 1.6,
    sodiumMg = 27.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 15.0),
    minerals = mapOf("Calcium (mg)" to 160.0, "Iron (mg)" to 1.46, "Potassium (mg)" to 369.0),
    source = "USDA SR28 NDB 11959, https://fdc.nal.usda.gov/download-datasets/",
)
