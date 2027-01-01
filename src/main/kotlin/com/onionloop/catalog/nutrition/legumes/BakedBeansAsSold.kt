package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val bakedBeansAsSold = Nutrition(
    name = "Baked Beans, As Sold",
    state = "As Sold",
    foodState = "Beans, baked, canned, plain or vegetarian",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 94.0,
    proteinGrams = 4.75,
    carbohydrateGrams = 21.14,
    sugarGrams = 7.96,
    fatGrams = 0.37,
    saturatedFatGrams = 0.071,
    fibreGrams = 4.1,
    sodiumMg = 343.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 34.0, "Iron (mg)" to 1.19, "Potassium (mg)" to 224.0),
    source = "USDA SR28 NDB 16006, https://fdc.nal.usda.gov/download-datasets/",
)
