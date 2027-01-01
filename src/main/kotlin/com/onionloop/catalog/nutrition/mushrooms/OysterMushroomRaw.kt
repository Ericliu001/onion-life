package com.onionloop.catalog.nutrition.mushrooms

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val oysterMushroomRaw = Nutrition(
    name = "Oyster Mushroom, Raw",
    state = "Raw",
    foodState = "Mushrooms, oyster, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 33.0,
    proteinGrams = 3.31,
    carbohydrateGrams = 6.09,
    sugarGrams = 1.11,
    fatGrams = 0.41,
    saturatedFatGrams = 0.062,
    fibreGrams = 2.3,
    sodiumMg = 18.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 1.33, "Potassium (mg)" to 420.0),
    source = "USDA SR28 NDB 11987, https://fdc.nal.usda.gov/download-datasets/",
)
