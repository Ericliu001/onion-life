package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val peanutButterAsSold = Nutrition(
    name = "Peanut Butter, As Sold",
    state = "As Sold",
    foodState = "Peanut butter, smooth style, with salt",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 598.0,
    proteinGrams = 22.21,
    carbohydrateGrams = 22.31,
    sugarGrams = 10.49,
    fatGrams = 51.36,
    saturatedFatGrams = 10.325,
    fibreGrams = 5.0,
    sodiumMg = 426.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 49.0, "Iron (mg)" to 1.74, "Potassium (mg)" to 558.0),
    source = "USDA SR28 NDB 16098, https://fdc.nal.usda.gov/download-datasets/",
)
