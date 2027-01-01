package com.onionloop.catalog.nutrition.bakeries

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val englishMuffinAsSold = Nutrition(
    name = "English Muffin, As Sold",
    state = "As Sold",
    foodState = "English muffins, plain, enriched, without calcium propionate(includes sourdough)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 235.0,
    proteinGrams = 7.7,
    carbohydrateGrams = 46.0,
    sugarGrams = null,
    fatGrams = 1.8,
    saturatedFatGrams = 0.259,
    fibreGrams = 2.7,
    sodiumMg = 464.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 52.0, "Iron (mg)" to 2.5, "Potassium (mg)" to 131.0),
    source = "USDA SR28 NDB 18437, https://fdc.nal.usda.gov/download-datasets/",
)
