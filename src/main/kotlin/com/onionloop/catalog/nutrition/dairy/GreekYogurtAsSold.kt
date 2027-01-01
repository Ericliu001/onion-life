package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val greekYogurtAsSold = Nutrition(
    name = "Greek Yogurt, As Sold",
    state = "As Sold",
    foodState = "Yogurt, Greek, plain, nonfat",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 59.0,
    proteinGrams = 10.19,
    carbohydrateGrams = 3.6,
    sugarGrams = 3.24,
    fatGrams = 0.39,
    saturatedFatGrams = 0.117,
    fibreGrams = 0.0,
    sodiumMg = 36.0,
    cholesterolMg = 5.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 110.0, "Iron (mg)" to 0.07, "Potassium (mg)" to 141.0),
    source = "USDA SR28 NDB 01256, https://fdc.nal.usda.gov/download-datasets/",
)
