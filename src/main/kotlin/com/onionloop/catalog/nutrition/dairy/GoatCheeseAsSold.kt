package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val goatCheeseAsSold = Nutrition(
    name = "Goat Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, goat, soft type",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 264.0,
    proteinGrams = 18.52,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 21.08,
    saturatedFatGrams = 14.575,
    fibreGrams = 0.0,
    sodiumMg = 459.0,
    cholesterolMg = 46.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 140.0, "Iron (mg)" to 1.9, "Potassium (mg)" to 26.0),
    source = "USDA SR28 NDB 01159, https://fdc.nal.usda.gov/download-datasets/",
)
