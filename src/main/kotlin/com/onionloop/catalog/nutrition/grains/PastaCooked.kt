package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pastaCooked = Nutrition(
    name = "Pasta, Cooked",
    state = "Cooked",
    foodState = "Pasta, cooked, enriched, without added salt",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 158.0,
    proteinGrams = 5.8,
    carbohydrateGrams = 30.86,
    sugarGrams = 0.56,
    fatGrams = 0.93,
    saturatedFatGrams = 0.176,
    fibreGrams = 1.8,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 7.0, "Iron (mg)" to 1.28, "Potassium (mg)" to 44.0),
    source = "USDA SR28 NDB 20121, https://fdc.nal.usda.gov/download-datasets/",
)
