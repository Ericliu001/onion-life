package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedKidneyBeansDrained = Nutrition(
    name = "Canned Kidney Beans, Drained",
    state = "Drained",
    foodState = "Beans, kidney, red, mature seeds, canned, drained solids",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 124.0,
    proteinGrams = 7.98,
    carbohydrateGrams = 21.49,
    sugarGrams = 3.8,
    fatGrams = 1.05,
    saturatedFatGrams = 0.181,
    fibreGrams = 5.5,
    sodiumMg = 231.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.2),
    minerals = mapOf("Calcium (mg)" to 57.0, "Iron (mg)" to 1.5, "Potassium (mg)" to 277.0),
    source = "USDA SR28 NDB 16145, https://fdc.nal.usda.gov/download-datasets/",
)
