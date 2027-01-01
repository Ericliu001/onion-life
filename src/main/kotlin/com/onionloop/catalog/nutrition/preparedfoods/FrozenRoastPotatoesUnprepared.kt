package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenRoastPotatoesUnprepared = Nutrition(
    name = "Frozen Roast Potatoes, Unprepared",
    state = "Unprepared",
    foodState = "Potatoes, roasted, salt added in processing, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 130.0,
    proteinGrams = 2.22,
    carbohydrateGrams = 26.15,
    sugarGrams = 0.69,
    fatGrams = 1.81,
    saturatedFatGrams = 0.167,
    fibreGrams = 2.6,
    sodiumMg = 298.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.7),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 0.5, "Potassium (mg)" to 450.0),
    source = "USDA SR28 NDB 11361, https://fdc.nal.usda.gov/download-datasets/",
)
