package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val napaCabbageRaw = Nutrition(
    name = "Napa Cabbage, Raw",
    state = "Raw",
    foodState = "Cabbage, chinese (pe-tsai), raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 16.0,
    proteinGrams = 1.2,
    carbohydrateGrams = 3.23,
    sugarGrams = 1.41,
    fatGrams = 0.2,
    saturatedFatGrams = 0.043,
    fibreGrams = 1.2,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 27.0),
    minerals = mapOf("Calcium (mg)" to 77.0, "Iron (mg)" to 0.31, "Potassium (mg)" to 238.0),
    source = "USDA SR28 NDB 11119, https://fdc.nal.usda.gov/download-datasets/",
)
