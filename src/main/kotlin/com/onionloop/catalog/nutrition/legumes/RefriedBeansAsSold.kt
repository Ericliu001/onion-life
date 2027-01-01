package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val refriedBeansAsSold = Nutrition(
    name = "Refried Beans, As Sold",
    state = "As Sold",
    foodState = "Refried beans, canned, traditional style (includes USDA commodity)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 90.0,
    proteinGrams = 4.98,
    carbohydrateGrams = 13.55,
    sugarGrams = 0.54,
    fatGrams = 2.01,
    saturatedFatGrams = 0.631,
    fibreGrams = 3.7,
    sodiumMg = 370.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 6.0),
    minerals = mapOf("Calcium (mg)" to 29.0, "Iron (mg)" to 1.44, "Potassium (mg)" to 319.0),
    source = "USDA SR28 NDB 16103, https://fdc.nal.usda.gov/download-datasets/",
)
