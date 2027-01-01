package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bagelAsSold = Nutrition(
    name = "Bagel, As Sold",
    state = "As Sold",
    foodState = "Bagels, plain, enriched, with calcium propionate (includes onion, poppy, sesame), toasted",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 287.0,
    proteinGrams = 11.14,
    carbohydrateGrams = 57.39,
    sugarGrams = 9.14,
    fatGrams = 1.43,
    saturatedFatGrams = 0.229,
    fibreGrams = 1.8,
    sodiumMg = 457.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 4.5, "Potassium (mg)" to 116.0),
    source = "USDA SR28 NDB 18002, https://fdc.nal.usda.gov/download-datasets/",
)
