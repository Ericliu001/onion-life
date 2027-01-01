package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val sausageRaw = Nutrition(
    name = "Sausage, Raw",
    state = "Raw",
    foodState = "Pork sausage, link/patty, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 288.0,
    proteinGrams = 15.39,
    carbohydrateGrams = 0.93,
    sugarGrams = 0.93,
    fatGrams = 24.8,
    saturatedFatGrams = 7.57,
    fibreGrams = 0.0,
    sodiumMg = 739.0,
    cholesterolMg = 70.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 8.0, "Iron (mg)" to 1.02, "Potassium (mg)" to 307.0),
    source = "USDA SR28 NDB 07063, https://fdc.nal.usda.gov/download-datasets/",
)
