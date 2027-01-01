package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val greenBeansRaw = Nutrition(
    name = "Green Beans, Raw",
    state = "Raw",
    foodState = "Beans, snap, green, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 31.0,
    proteinGrams = 1.83,
    carbohydrateGrams = 6.97,
    sugarGrams = 3.26,
    fatGrams = 0.22,
    saturatedFatGrams = 0.05,
    fibreGrams = 2.7,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 12.2),
    minerals = mapOf("Calcium (mg)" to 37.0, "Iron (mg)" to 1.03, "Potassium (mg)" to 211.0),
    source = "USDA SR28 NDB 11052, https://fdc.nal.usda.gov/download-datasets/",
)
