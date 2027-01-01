package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedBeetsDrained = Nutrition(
    name = "Canned Beets, Drained",
    state = "Drained",
    foodState = "Beets, canned, drained solids",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 31.0,
    proteinGrams = 0.91,
    carbohydrateGrams = 7.21,
    sugarGrams = 5.51,
    fatGrams = 0.14,
    saturatedFatGrams = 0.022,
    fibreGrams = 1.8,
    sodiumMg = 194.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 4.1),
    minerals = mapOf("Calcium (mg)" to 15.0, "Iron (mg)" to 1.82, "Potassium (mg)" to 148.0),
    source = "USDA SR28 NDB 11084, https://fdc.nal.usda.gov/download-datasets/",
)
