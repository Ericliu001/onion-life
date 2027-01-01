package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenChickenNuggetsUnprepared = Nutrition(
    name = "Frozen Chicken Nuggets, Unprepared",
    state = "Unprepared",
    foodState = "Chicken, nuggets, dark and white meat, precooked, frozen, not reheated",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 260.0,
    proteinGrams = 12.43,
    carbohydrateGrams = 16.32,
    sugarGrams = 0.79,
    fatGrams = 16.14,
    saturatedFatGrams = 3.203,
    fibreGrams = 1.3,
    sodiumMg = 560.0,
    cholesterolMg = 32.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 21.0, "Iron (mg)" to 0.91, "Potassium (mg)" to 223.0),
    source = "USDA SR28 NDB 22974, https://fdc.nal.usda.gov/download-datasets/",
)
