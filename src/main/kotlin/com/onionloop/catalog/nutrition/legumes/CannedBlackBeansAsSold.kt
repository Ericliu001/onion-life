package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedBlackBeansAsSold = Nutrition(
    name = "Canned Black Beans, As Sold",
    state = "As Sold",
    foodState = "Beans, black, mature seeds, canned, low sodium",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 91.0,
    proteinGrams = 6.03,
    carbohydrateGrams = 16.55,
    sugarGrams = 0.23,
    fatGrams = 0.29,
    saturatedFatGrams = 0.075,
    fibreGrams = 6.9,
    sodiumMg = 138.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.7),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 1.9, "Potassium (mg)" to 308.0),
    source = "USDA SR28 NDB 16316, https://fdc.nal.usda.gov/download-datasets/",
)
