package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val prunesDry = Nutrition(
    name = "Prunes, Dry",
    state = "Dry",
    foodState = "Plums, dried (prunes), uncooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 240.0,
    proteinGrams = 2.18,
    carbohydrateGrams = 63.88,
    sugarGrams = 38.13,
    fatGrams = 0.38,
    saturatedFatGrams = 0.088,
    fibreGrams = 7.1,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.6),
    minerals = mapOf("Calcium (mg)" to 43.0, "Iron (mg)" to 0.93, "Potassium (mg)" to 732.0),
    source = "USDA SR28 NDB 09291, https://fdc.nal.usda.gov/download-datasets/",
)
