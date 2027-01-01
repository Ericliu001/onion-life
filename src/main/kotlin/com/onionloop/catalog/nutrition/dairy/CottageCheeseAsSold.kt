package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cottageCheeseAsSold = Nutrition(
    name = "Cottage Cheese, As Sold",
    state = "As Sold",
    foodState = "Cheese, cottage, lowfat, 1% milkfat",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 72.0,
    proteinGrams = 12.39,
    carbohydrateGrams = 2.72,
    sugarGrams = 2.72,
    fatGrams = 1.02,
    saturatedFatGrams = 0.645,
    fibreGrams = 0.0,
    sodiumMg = 406.0,
    cholesterolMg = 4.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 61.0, "Iron (mg)" to 0.14, "Potassium (mg)" to 86.0),
    source = "USDA SR28 NDB 01016, https://fdc.nal.usda.gov/download-datasets/",
)
