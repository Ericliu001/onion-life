package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenGreenBeansUnprepared = Nutrition(
    name = "Frozen Green Beans, Unprepared",
    state = "Unprepared",
    foodState = "Beans, snap, green, frozen, all styles, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 39.0,
    proteinGrams = 1.79,
    carbohydrateGrams = 7.54,
    sugarGrams = 2.21,
    fatGrams = 0.21,
    saturatedFatGrams = 0.047,
    fibreGrams = 2.6,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 12.9),
    minerals = mapOf("Calcium (mg)" to 42.0, "Iron (mg)" to 0.85, "Potassium (mg)" to 186.0),
    source = "USDA SR28 NDB 11060, https://fdc.nal.usda.gov/download-datasets/",
)
