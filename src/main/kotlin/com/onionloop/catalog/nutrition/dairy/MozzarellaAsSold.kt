package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mozzarellaAsSold = Nutrition(
    name = "Mozzarella, As Sold",
    state = "As Sold",
    foodState = "Cheese, mozzarella, whole milk",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 300.0,
    proteinGrams = 22.17,
    carbohydrateGrams = 2.19,
    sugarGrams = 1.03,
    fatGrams = 22.35,
    saturatedFatGrams = 13.152,
    fibreGrams = 0.0,
    sodiumMg = 627.0,
    cholesterolMg = 79.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 505.0, "Iron (mg)" to 0.44, "Potassium (mg)" to 76.0),
    source = "USDA SR28 NDB 01026, https://fdc.nal.usda.gov/download-datasets/",
)
