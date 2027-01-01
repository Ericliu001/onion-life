package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenBeefPattiesUnprepared = Nutrition(
    name = "Frozen Beef Patties, Unprepared",
    state = "Unprepared",
    foodState = "Beef, ground, 90% lean meat / 10% fat, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 176.0,
    proteinGrams = 20.0,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 10.0,
    saturatedFatGrams = 3.927,
    fibreGrams = 0.0,
    sodiumMg = 66.0,
    cholesterolMg = 65.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 12.0, "Iron (mg)" to 2.24, "Potassium (mg)" to 321.0),
    source = "USDA SR28 NDB 23562, https://fdc.nal.usda.gov/download-datasets/",
)
