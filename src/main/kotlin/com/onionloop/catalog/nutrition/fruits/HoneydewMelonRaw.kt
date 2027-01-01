package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val honeydewMelonRaw = Nutrition(
    name = "Honeydew Melon, Raw",
    state = "Raw",
    foodState = "Melons, honeydew, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 36.0,
    proteinGrams = 0.54,
    carbohydrateGrams = 9.09,
    sugarGrams = 8.12,
    fatGrams = 0.14,
    saturatedFatGrams = 0.038,
    fibreGrams = 0.8,
    sodiumMg = 18.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 18.0),
    minerals = mapOf("Calcium (mg)" to 6.0, "Iron (mg)" to 0.17, "Potassium (mg)" to 228.0),
    source = "USDA SR28 NDB 09184, https://fdc.nal.usda.gov/download-datasets/",
)
