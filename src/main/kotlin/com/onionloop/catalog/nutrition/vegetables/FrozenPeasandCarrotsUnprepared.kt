package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenPeasandCarrotsUnprepared = Nutrition(
    name = "Frozen Peas and Carrots, Unprepared",
    state = "Unprepared",
    foodState = "Peas and carrots, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 53.0,
    proteinGrams = 3.4,
    carbohydrateGrams = 11.15,
    sugarGrams = null,
    fatGrams = 0.47,
    saturatedFatGrams = 0.084,
    fibreGrams = 3.4,
    sodiumMg = 79.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 11.2),
    minerals = mapOf("Calcium (mg)" to 27.0, "Iron (mg)" to 1.09, "Potassium (mg)" to 194.0),
    source = "USDA SR28 NDB 11322, https://fdc.nal.usda.gov/download-datasets/",
)
