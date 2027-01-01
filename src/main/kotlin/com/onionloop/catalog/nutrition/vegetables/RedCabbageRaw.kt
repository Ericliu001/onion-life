package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val redCabbageRaw = Nutrition(
    name = "Red Cabbage, Raw",
    state = "Raw",
    foodState = "Cabbage, red, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 31.0,
    proteinGrams = 1.43,
    carbohydrateGrams = 7.37,
    sugarGrams = 3.83,
    fatGrams = 0.16,
    saturatedFatGrams = 0.021,
    fibreGrams = 2.1,
    sodiumMg = 27.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 57.0),
    minerals = mapOf("Calcium (mg)" to 45.0, "Iron (mg)" to 0.8, "Potassium (mg)" to 243.0),
    source = "USDA SR28 NDB 11112, https://fdc.nal.usda.gov/download-datasets/",
)
