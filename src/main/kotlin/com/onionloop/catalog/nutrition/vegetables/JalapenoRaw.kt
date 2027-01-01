package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val jalapenoRaw = Nutrition(
    name = "Jalapeno, Raw",
    state = "Raw",
    foodState = "Peppers, jalapeno, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 29.0,
    proteinGrams = 0.91,
    carbohydrateGrams = 6.5,
    sugarGrams = 4.12,
    fatGrams = 0.37,
    saturatedFatGrams = 0.092,
    fibreGrams = 2.8,
    sodiumMg = 3.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 118.6),
    minerals = mapOf("Calcium (mg)" to 12.0, "Iron (mg)" to 0.25, "Potassium (mg)" to 248.0),
    source = "USDA SR28 NDB 11979, https://fdc.nal.usda.gov/download-datasets/",
)
