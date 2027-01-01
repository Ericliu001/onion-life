package com.onionloop.catalog.nutrition.herbs

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val corianderRaw = Nutrition(
    name = "Coriander, Raw",
    state = "Raw",
    foodState = "Coriander (cilantro) leaves, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 23.0,
    proteinGrams = 2.13,
    carbohydrateGrams = 3.67,
    sugarGrams = 0.87,
    fatGrams = 0.52,
    saturatedFatGrams = 0.014,
    fibreGrams = 2.8,
    sodiumMg = 46.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 27.0),
    minerals = mapOf("Calcium (mg)" to 67.0, "Iron (mg)" to 1.77, "Potassium (mg)" to 521.0),
    source = "USDA SR28 NDB 11165, https://fdc.nal.usda.gov/download-datasets/",
)
