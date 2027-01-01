package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val driedCranberriesDry = Nutrition(
    name = "Dried Cranberries, Dry",
    state = "Dry",
    foodState = "Cranberries, dried, sweetened",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 308.0,
    proteinGrams = 0.17,
    carbohydrateGrams = 82.8,
    sugarGrams = 72.56,
    fatGrams = 1.09,
    saturatedFatGrams = 0.088,
    fibreGrams = 5.3,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.2),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.39, "Potassium (mg)" to 49.0),
    source = "USDA SR28 NDB 09079, https://fdc.nal.usda.gov/download-datasets/",
)
