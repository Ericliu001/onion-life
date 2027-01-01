package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenZucchiniUnprepared = Nutrition(
    name = "Frozen Zucchini, Unprepared",
    state = "Unprepared",
    foodState = "Squash, summer, zucchini, includes skin, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 17.0,
    proteinGrams = 1.16,
    carbohydrateGrams = 3.58,
    sugarGrams = 1.71,
    fatGrams = 0.13,
    saturatedFatGrams = 0.027,
    fibreGrams = 1.3,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.3),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 0.51, "Potassium (mg)" to 218.0),
    source = "USDA SR28 NDB 11479, https://fdc.nal.usda.gov/download-datasets/",
)
