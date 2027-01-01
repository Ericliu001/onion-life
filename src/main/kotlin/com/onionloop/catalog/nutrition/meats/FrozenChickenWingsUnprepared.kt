package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenChickenWingsUnprepared = Nutrition(
    name = "Frozen Chicken Wings, Unprepared",
    state = "Unprepared",
    foodState = "Chicken, broilers or fryers, wing, meat and skin, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 191.0,
    proteinGrams = 17.52,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 12.85,
    saturatedFatGrams = 3.535,
    fibreGrams = 0.0,
    sodiumMg = 84.0,
    cholesterolMg = 111.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 11.0, "Iron (mg)" to 0.46, "Potassium (mg)" to 187.0),
    source = "USDA SR28 NDB 05100, https://fdc.nal.usda.gov/download-datasets/",
)
