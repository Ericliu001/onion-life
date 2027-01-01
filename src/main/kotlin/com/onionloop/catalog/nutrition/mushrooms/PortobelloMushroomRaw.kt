package com.onionloop.catalog.nutrition.mushrooms

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val portobelloMushroomRaw = Nutrition(
    name = "Portobello Mushroom, Raw",
    state = "Raw",
    foodState = "Mushrooms, portabella, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 22.0,
    proteinGrams = 2.11,
    carbohydrateGrams = 3.87,
    sugarGrams = 2.5,
    fatGrams = 0.35,
    saturatedFatGrams = 0.06,
    fibreGrams = 1.3,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.31, "Potassium (mg)" to 364.0),
    source = "USDA SR28 NDB 11265, https://fdc.nal.usda.gov/download-datasets/",
)
