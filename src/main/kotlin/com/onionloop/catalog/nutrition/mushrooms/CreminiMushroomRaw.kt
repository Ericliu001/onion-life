package com.onionloop.catalog.nutrition.mushrooms

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val creminiMushroomRaw = Nutrition(
    name = "Cremini Mushroom, Raw",
    state = "Raw",
    foodState = "Mushrooms, brown, italian, or crimini, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 22.0,
    proteinGrams = 2.5,
    carbohydrateGrams = 4.3,
    sugarGrams = 1.72,
    fatGrams = 0.1,
    saturatedFatGrams = 0.014,
    fibreGrams = 0.6,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 0.4, "Potassium (mg)" to 448.0),
    source = "USDA SR28 NDB 11266, https://fdc.nal.usda.gov/download-datasets/",
)
