package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sunflowerSeedsDry = Nutrition(
    name = "Sunflower Seeds, Dry",
    state = "Dry",
    foodState = "Seeds, sunflower seed kernels, dried",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 584.0,
    proteinGrams = 20.78,
    carbohydrateGrams = 20.0,
    sugarGrams = 2.62,
    fatGrams = 51.46,
    saturatedFatGrams = 4.455,
    fibreGrams = 8.6,
    sodiumMg = 9.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.4),
    minerals = mapOf("Calcium (mg)" to 78.0, "Iron (mg)" to 5.25, "Potassium (mg)" to 645.0),
    source = "USDA SR28 NDB 12036, https://fdc.nal.usda.gov/download-datasets/",
)
