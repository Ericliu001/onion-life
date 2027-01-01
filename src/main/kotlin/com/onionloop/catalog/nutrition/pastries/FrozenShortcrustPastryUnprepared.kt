package com.onionloop.catalog.nutrition.pastries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenShortcrustPastryUnprepared = Nutrition(
    name = "Frozen Shortcrust Pastry, Unprepared",
    state = "Unprepared",
    foodState = "Pie crust, standard-type, frozen, ready-to-bake, enriched",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 457.0,
    proteinGrams = 6.16,
    carbohydrateGrams = 48.62,
    sugarGrams = 3.72,
    fatGrams = 26.07,
    saturatedFatGrams = 8.159,
    fibreGrams = 2.5,
    sodiumMg = 409.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 19.0, "Iron (mg)" to 2.6, "Potassium (mg)" to 97.0),
    source = "USDA SR28 NDB 18334, https://fdc.nal.usda.gov/download-datasets/",
)
