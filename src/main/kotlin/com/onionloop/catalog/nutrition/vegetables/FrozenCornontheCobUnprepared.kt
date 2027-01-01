package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCornontheCobUnprepared = Nutrition(
    name = "Frozen Corn on the Cob, Unprepared",
    state = "Unprepared",
    foodState = "Corn, sweet, yellow, frozen, kernels on cob, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 98.0,
    proteinGrams = 3.28,
    carbohydrateGrams = 23.5,
    sugarGrams = 3.78,
    fatGrams = 0.78,
    saturatedFatGrams = 0.12,
    fibreGrams = 2.8,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 7.2),
    minerals = mapOf("Calcium (mg)" to 4.0, "Iron (mg)" to 0.68, "Potassium (mg)" to 294.0),
    source = "USDA SR28 NDB 11180, https://fdc.nal.usda.gov/download-datasets/",
)
