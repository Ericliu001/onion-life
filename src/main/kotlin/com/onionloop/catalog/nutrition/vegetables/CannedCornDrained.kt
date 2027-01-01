package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedCornDrained = Nutrition(
    name = "Canned Corn, Drained",
    state = "Drained",
    foodState = "Corn, sweet, yellow, canned, whole kernel, drained solids",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 67.0,
    proteinGrams = 2.29,
    carbohydrateGrams = 14.34,
    sugarGrams = 4.44,
    fatGrams = 1.22,
    saturatedFatGrams = 0.245,
    fibreGrams = 2.0,
    sodiumMg = 205.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.8),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.27, "Potassium (mg)" to 132.0),
    source = "USDA SR28 NDB 11172, https://fdc.nal.usda.gov/download-datasets/",
)
