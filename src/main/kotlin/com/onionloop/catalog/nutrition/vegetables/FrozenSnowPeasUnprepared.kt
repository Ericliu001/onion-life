package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenSnowPeasUnprepared = Nutrition(
    name = "Frozen Snow Peas, Unprepared",
    state = "Unprepared",
    foodState = "Peas, edible-podded, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 42.0,
    proteinGrams = 2.8,
    carbohydrateGrams = 7.2,
    sugarGrams = null,
    fatGrams = 0.3,
    saturatedFatGrams = 0.058,
    fibreGrams = 3.1,
    sodiumMg = 4.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 22.0),
    minerals = mapOf("Calcium (mg)" to 50.0, "Iron (mg)" to 2.0, "Potassium (mg)" to 192.0),
    source = "USDA SR28 NDB 11302, https://fdc.nal.usda.gov/download-datasets/",
)
