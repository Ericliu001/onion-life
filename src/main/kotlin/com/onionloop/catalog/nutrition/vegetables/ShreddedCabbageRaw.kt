package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val shreddedCabbageRaw = Nutrition(
    name = "Shredded Cabbage, Raw",
    state = "Raw",
    foodState = "Cabbage, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 25.0,
    proteinGrams = 1.28,
    carbohydrateGrams = 5.8,
    sugarGrams = 3.2,
    fatGrams = 0.1,
    saturatedFatGrams = 0.034,
    fibreGrams = 2.5,
    sodiumMg = 18.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 36.6),
    minerals = mapOf("Calcium (mg)" to 40.0, "Iron (mg)" to 0.47, "Potassium (mg)" to 170.0),
    source = "USDA SR28 NDB 11109, https://fdc.nal.usda.gov/download-datasets/",
)
