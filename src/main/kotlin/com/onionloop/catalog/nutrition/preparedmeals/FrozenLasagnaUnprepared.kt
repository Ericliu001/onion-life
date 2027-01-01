package com.onionloop.catalog.nutrition.preparedmeals

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenLasagnaUnprepared = Nutrition(
    name = "Frozen Lasagna, Unprepared",
    state = "Unprepared",
    foodState = "Lasagna with meat & sauce, frozen entree",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 124.0,
    proteinGrams = 6.63,
    carbohydrateGrams = 14.39,
    sugarGrams = 2.96,
    fatGrams = 4.42,
    saturatedFatGrams = 2.067,
    fibreGrams = 1.4,
    sodiumMg = 347.0,
    cholesterolMg = 14.0,
    vitamins = mapOf("C (mg)" to 4.1),
    minerals = mapOf("Calcium (mg)" to 73.0, "Iron (mg)" to 0.65, "Potassium (mg)" to 184.0),
    source = "USDA SR28 NDB 22916, https://fdc.nal.usda.gov/download-datasets/",
)
