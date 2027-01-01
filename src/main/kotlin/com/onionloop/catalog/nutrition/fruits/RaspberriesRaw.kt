package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val raspberriesRaw = Nutrition(
    name = "Raspberries, Raw",
    state = "Raw",
    foodState = "Raspberries, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 52.0,
    proteinGrams = 1.2,
    carbohydrateGrams = 11.94,
    sugarGrams = 4.42,
    fatGrams = 0.65,
    saturatedFatGrams = 0.019,
    fibreGrams = 6.5,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 26.2),
    minerals = mapOf("Calcium (mg)" to 25.0, "Iron (mg)" to 0.69, "Potassium (mg)" to 151.0),
    source = "USDA SR28 NDB 09302, https://fdc.nal.usda.gov/download-datasets/",
)
