package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenRaspberriesUnprepared = Nutrition(
    name = "Frozen Raspberries, Unprepared",
    state = "Unprepared",
    foodState = "Raspberries, frozen, unsweetened",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 52.0,
    proteinGrams = 1.2,
    carbohydrateGrams = 11.94,
    sugarGrams = 4.42,
    fatGrams = 0.65,
    saturatedFatGrams = null,
    fibreGrams = 6.5,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 26.2),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.69, "Potassium (mg)" to 151.0),
    source = "USDA SR28 NDB 09518, https://fdc.nal.usda.gov/download-datasets/",
)
