package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val instantNoodlesDry = Nutrition(
    name = "Instant Noodles, Dry",
    state = "Dry",
    foodState = "Soup, ramen noodle, any flavor, dry",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 440.0,
    proteinGrams = 10.17,
    carbohydrateGrams = 60.26,
    sugarGrams = 1.98,
    fatGrams = 17.59,
    saturatedFatGrams = 8.117,
    fibreGrams = 2.9,
    sodiumMg = 1855.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.3),
    minerals = mapOf("Calcium (mg)" to 21.0, "Iron (mg)" to 4.11, "Potassium (mg)" to 181.0),
    source = "USDA SR28 NDB 06583, https://fdc.nal.usda.gov/download-datasets/",
)
