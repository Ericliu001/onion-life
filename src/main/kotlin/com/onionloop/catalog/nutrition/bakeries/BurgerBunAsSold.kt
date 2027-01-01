package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val burgerBunAsSold = Nutrition(
    name = "Burger Bun, As Sold",
    state = "As Sold",
    foodState = "Rolls, hamburger or hotdog, plain",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 279.0,
    proteinGrams = 9.77,
    carbohydrateGrams = 50.12,
    sugarGrams = 7.28,
    fatGrams = 3.91,
    saturatedFatGrams = 0.842,
    fibreGrams = 1.8,
    sodiumMg = 494.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.3),
    minerals = mapOf("Calcium (mg)" to 144.0, "Iron (mg)" to 3.43, "Potassium (mg)" to 122.0),
    source = "USDA SR28 NDB 18350, https://fdc.nal.usda.gov/download-datasets/",
)
