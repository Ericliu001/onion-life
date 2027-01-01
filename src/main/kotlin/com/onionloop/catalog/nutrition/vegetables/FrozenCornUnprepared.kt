package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCornUnprepared = Nutrition(
    name = "Frozen Corn, Unprepared",
    state = "Unprepared",
    foodState = "Corn, sweet, yellow, frozen, kernels cut off cob, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 88.0,
    proteinGrams = 3.02,
    carbohydrateGrams = 20.71,
    sugarGrams = 2.5,
    fatGrams = 0.78,
    saturatedFatGrams = 0.119,
    fibreGrams = 2.1,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.4),
    minerals = mapOf("Calcium (mg)" to 4.0, "Iron (mg)" to 0.42, "Potassium (mg)" to 213.0),
    source = "USDA SR28 NDB 11178, https://fdc.nal.usda.gov/download-datasets/",
)
