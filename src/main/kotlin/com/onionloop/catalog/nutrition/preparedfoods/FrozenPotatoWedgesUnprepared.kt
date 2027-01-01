package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenPotatoWedgesUnprepared = Nutrition(
    name = "Frozen Potato Wedges, Unprepared",
    state = "Unprepared",
    foodState = "USDA Commodity, Potato wedges, frozen",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 123.0,
    proteinGrams = 2.7,
    carbohydrateGrams = 25.5,
    sugarGrams = 0.3,
    fatGrams = 2.2,
    saturatedFatGrams = 0.55,
    fibreGrams = 2.0,
    sodiumMg = 49.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 11.2),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 0.7, "Potassium (mg)" to 394.0),
    source = "USDA SR28 NDB 11410, https://fdc.nal.usda.gov/download-datasets/",
)
