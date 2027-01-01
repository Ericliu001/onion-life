package com.onionloop.catalog.nutrition.dairy

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val plainYogurtAsSold = Nutrition(
    name = "Plain Yogurt, As Sold",
    state = "As Sold",
    foodState = "Yogurt, plain, whole milk, 8 grams protein per 8 ounce",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 61.0,
    proteinGrams = 3.47,
    carbohydrateGrams = 4.66,
    sugarGrams = 4.66,
    fatGrams = 3.25,
    saturatedFatGrams = 2.096,
    fibreGrams = 0.0,
    sodiumMg = 46.0,
    cholesterolMg = 13.0,
    vitamins = mapOf("C (mg)" to 0.5),
    minerals = mapOf("Calcium (mg)" to 121.0, "Iron (mg)" to 0.05, "Potassium (mg)" to 155.0),
    source = "USDA SR28 NDB 01116, https://fdc.nal.usda.gov/download-datasets/",
)
