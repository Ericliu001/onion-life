package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val eggNoodlesDry = Nutrition(
    name = "Egg Noodles, Dry",
    state = "Dry",
    foodState = "Noodles, egg, dry, enriched",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 384.0,
    proteinGrams = 14.16,
    carbohydrateGrams = 71.27,
    sugarGrams = 1.88,
    fatGrams = 4.44,
    saturatedFatGrams = 1.18,
    fibreGrams = 3.3,
    sodiumMg = 21.0,
    cholesterolMg = 84.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 4.01, "Potassium (mg)" to 244.0),
    source = "USDA SR28 NDB 20109, https://fdc.nal.usda.gov/download-datasets/",
)
