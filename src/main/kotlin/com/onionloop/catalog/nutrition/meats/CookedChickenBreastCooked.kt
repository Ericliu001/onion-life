package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cookedChickenBreastCooked = Nutrition(
    name = "Cooked Chicken Breast, Cooked",
    state = "Cooked",
    foodState = "Chicken, broilers or fryers, breast, meat only, cooked, roasted",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 165.0,
    proteinGrams = 31.02,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 3.57,
    saturatedFatGrams = 1.01,
    fibreGrams = 0.0,
    sodiumMg = 74.0,
    cholesterolMg = 85.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 1.04, "Potassium (mg)" to 256.0),
    source = "USDA SR28 NDB 05064, https://fdc.nal.usda.gov/download-datasets/",
)
