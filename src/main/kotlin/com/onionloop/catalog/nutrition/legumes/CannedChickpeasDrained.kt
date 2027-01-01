package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedChickpeasDrained = Nutrition(
    name = "Canned Chickpeas, Drained",
    state = "Drained",
    foodState = "Chickpeas (garbanzo beans, bengal gram), mature seeds, canned, drained solids",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 139.0,
    proteinGrams = 7.05,
    carbohydrateGrams = 22.53,
    sugarGrams = 4.01,
    fatGrams = 2.77,
    saturatedFatGrams = 0.214,
    fibreGrams = 6.4,
    sodiumMg = 246.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.1),
    minerals = mapOf("Calcium (mg)" to 45.0, "Iron (mg)" to 1.07, "Potassium (mg)" to 126.0),
    source = "USDA SR28 NDB 16358, https://fdc.nal.usda.gov/download-datasets/",
)
