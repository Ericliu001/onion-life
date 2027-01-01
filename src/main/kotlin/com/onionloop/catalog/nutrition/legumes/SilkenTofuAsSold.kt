package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val silkenTofuAsSold = Nutrition(
    name = "Silken Tofu, As Sold",
    state = "As Sold",
    foodState = "Tofu, soft, prepared with calcium sulfate and magnesium chloride (nigari)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 61.0,
    proteinGrams = 7.17,
    carbohydrateGrams = 1.18,
    sugarGrams = 0.7,
    fatGrams = 3.69,
    saturatedFatGrams = 0.533,
    fibreGrams = 0.2,
    sodiumMg = 8.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.2),
    minerals = mapOf("Calcium (mg)" to 111.0, "Iron (mg)" to 1.11, "Potassium (mg)" to 120.0),
    source = "USDA SR28 NDB 16127, https://fdc.nal.usda.gov/download-datasets/",
)
