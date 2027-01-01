package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sesameSeedsDry = Nutrition(
    name = "Sesame Seeds, Dry",
    state = "Dry",
    foodState = "Seeds, sesame seeds, whole, dried",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 573.0,
    proteinGrams = 17.73,
    carbohydrateGrams = 23.45,
    sugarGrams = 0.3,
    fatGrams = 49.67,
    saturatedFatGrams = 6.957,
    fibreGrams = 11.8,
    sodiumMg = 11.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 975.0, "Iron (mg)" to 14.55, "Potassium (mg)" to 468.0),
    source = "USDA SR28 NDB 12023, https://fdc.nal.usda.gov/download-datasets/",
)
