package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenChickenPattiesUnprepared = Nutrition(
    name = "Frozen Chicken Patties, Unprepared",
    state = "Unprepared",
    foodState = "Chicken patty, frozen, uncooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 292.0,
    proteinGrams = 14.33,
    carbohydrateGrams = 13.61,
    sugarGrams = 0.0,
    fatGrams = 20.04,
    saturatedFatGrams = 4.013,
    fibreGrams = 1.2,
    sodiumMg = 518.0,
    cholesterolMg = 45.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 20.0, "Iron (mg)" to 0.93, "Potassium (mg)" to 248.0),
    source = "USDA SR28 NDB 05323, https://fdc.nal.usda.gov/download-datasets/",
)
