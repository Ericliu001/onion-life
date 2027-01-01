package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val icebergLettuceRaw = Nutrition(
    name = "Iceberg Lettuce, Raw",
    state = "Raw",
    foodState = "Lettuce, iceberg (includes crisphead types), raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 14.0,
    proteinGrams = 0.9,
    carbohydrateGrams = 2.97,
    sugarGrams = 1.97,
    fatGrams = 0.14,
    saturatedFatGrams = 0.018,
    fibreGrams = 1.2,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.8),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 0.41, "Potassium (mg)" to 141.0),
    source = "USDA SR28 NDB 11252, https://fdc.nal.usda.gov/download-datasets/",
)
