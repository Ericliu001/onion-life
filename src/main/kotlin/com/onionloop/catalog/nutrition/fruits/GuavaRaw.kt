package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val guavaRaw = Nutrition(
    name = "Guava, Raw",
    state = "Raw",
    foodState = "Guavas, common, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 68.0,
    proteinGrams = 2.55,
    carbohydrateGrams = 14.32,
    sugarGrams = 8.92,
    fatGrams = 0.95,
    saturatedFatGrams = 0.272,
    fibreGrams = 5.4,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 228.3),
    minerals = mapOf("Calcium (mg)" to 18.0, "Iron (mg)" to 0.26, "Potassium (mg)" to 417.0),
    source = "USDA SR28 NDB 09139, https://fdc.nal.usda.gov/download-datasets/",
)
