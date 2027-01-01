package com.onionloop.catalog.nutrition.sauces

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val tomatoSauceAsSold = Nutrition(
    name = "Tomato Sauce, As Sold",
    state = "As Sold",
    foodState = "Catsup",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 101.0,
    proteinGrams = 1.04,
    carbohydrateGrams = 27.4,
    sugarGrams = 21.27,
    fatGrams = 0.1,
    saturatedFatGrams = 0.014,
    fibreGrams = 0.3,
    sodiumMg = 907.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.1),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 0.35, "Potassium (mg)" to 281.0),
    source = "USDA SR28 NDB 11935, https://fdc.nal.usda.gov/download-datasets/",
)
