package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val baguetteAsSold = Nutrition(
    name = "Baguette, As Sold",
    state = "As Sold",
    foodState = "Bread, french or vienna (includes sourdough)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 272.0,
    proteinGrams = 10.75,
    carbohydrateGrams = 51.88,
    sugarGrams = 4.62,
    fatGrams = 2.42,
    saturatedFatGrams = 0.529,
    fibreGrams = 2.2,
    sodiumMg = 602.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 52.0, "Iron (mg)" to 3.91, "Potassium (mg)" to 117.0),
    source = "USDA SR28 NDB 18029, https://fdc.nal.usda.gov/download-datasets/",
)
