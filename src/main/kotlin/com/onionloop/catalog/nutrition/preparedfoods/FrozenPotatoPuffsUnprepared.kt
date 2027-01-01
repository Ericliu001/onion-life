package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenPotatoPuffsUnprepared = Nutrition(
    name = "Frozen Potato Puffs, Unprepared",
    state = "Unprepared",
    foodState = "Potato puffs, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 178.0,
    proteinGrams = 1.93,
    carbohydrateGrams = 24.8,
    sugarGrams = 0.28,
    fatGrams = 8.71,
    saturatedFatGrams = 1.418,
    fibreGrams = 2.3,
    sodiumMg = 428.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.9),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.47, "Potassium (mg)" to 247.0),
    source = "USDA SR28 NDB 11398, https://fdc.nal.usda.gov/download-datasets/",
)
