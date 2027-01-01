package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val instantMashedPotatoesDry = Nutrition(
    name = "Instant Mashed Potatoes, Dry",
    state = "Dry",
    foodState = "Potatoes, mashed, dehydrated, flakes without milk, dry form",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 354.0,
    proteinGrams = 8.34,
    carbohydrateGrams = 81.17,
    sugarGrams = 3.36,
    fatGrams = 0.41,
    saturatedFatGrams = 0.169,
    fibreGrams = 6.6,
    sodiumMg = 77.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 81.0),
    minerals = mapOf("Calcium (mg)" to 27.0, "Iron (mg)" to 1.21, "Potassium (mg)" to 1098.0),
    source = "USDA SR28 NDB 11378, https://fdc.nal.usda.gov/download-datasets/",
)
