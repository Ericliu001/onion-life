package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pumpkinSeedsDry = Nutrition(
    name = "Pumpkin Seeds, Dry",
    state = "Dry",
    foodState = "Seeds, pumpkin and squash seed kernels, dried",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 559.0,
    proteinGrams = 30.23,
    carbohydrateGrams = 10.71,
    sugarGrams = 1.4,
    fatGrams = 49.05,
    saturatedFatGrams = 8.659,
    fibreGrams = 6.0,
    sodiumMg = 7.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.9),
    minerals = mapOf("Calcium (mg)" to 46.0, "Iron (mg)" to 8.82, "Potassium (mg)" to 809.0),
    source = "USDA SR28 NDB 12014, https://fdc.nal.usda.gov/download-datasets/",
)
