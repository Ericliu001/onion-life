package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val rotisserieChickenCooked = Nutrition(
    name = "Rotisserie Chicken, Cooked",
    state = "Cooked",
    foodState = "Chicken, broiler, rotisserie, BBQ, breast meat only",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 144.0,
    proteinGrams = 28.04,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 3.57,
    saturatedFatGrams = 0.863,
    fibreGrams = 0.0,
    sodiumMg = 328.0,
    cholesterolMg = 86.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.46, "Potassium (mg)" to 284.0),
    source = "USDA SR28 NDB 05000, https://fdc.nal.usda.gov/download-datasets/",
)
