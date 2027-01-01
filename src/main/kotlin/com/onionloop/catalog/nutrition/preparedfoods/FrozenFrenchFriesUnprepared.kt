package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenFrenchFriesUnprepared = Nutrition(
    name = "Frozen French Fries, Unprepared",
    state = "Unprepared",
    foodState = "Potatoes, french fried, all types, salt added in processing, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 147.0,
    proteinGrams = 2.24,
    carbohydrateGrams = 24.81,
    sugarGrams = 0.2,
    fatGrams = 4.66,
    saturatedFatGrams = 1.005,
    fibreGrams = 1.9,
    sodiumMg = 332.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 17.3),
    minerals = mapOf("Calcium (mg)" to 9.0, "Iron (mg)" to 0.62, "Potassium (mg)" to 408.0),
    source = "USDA SR28 NDB 11402, https://fdc.nal.usda.gov/download-datasets/",
)
