package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val flaxseedDry = Nutrition(
    name = "Flaxseed, Dry",
    state = "Dry",
    foodState = "Seeds, flaxseed",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 534.0,
    proteinGrams = 18.29,
    carbohydrateGrams = 28.88,
    sugarGrams = 1.55,
    fatGrams = 42.16,
    saturatedFatGrams = 3.663,
    fibreGrams = 27.3,
    sodiumMg = 30.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.6),
    minerals = mapOf("Calcium (mg)" to 255.0, "Iron (mg)" to 5.73, "Potassium (mg)" to 813.0),
    source = "USDA SR28 NDB 12220, https://fdc.nal.usda.gov/download-datasets/",
)
