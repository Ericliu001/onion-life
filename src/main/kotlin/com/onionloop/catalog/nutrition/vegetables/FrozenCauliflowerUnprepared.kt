package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCauliflowerUnprepared = Nutrition(
    name = "Frozen Cauliflower, Unprepared",
    state = "Unprepared",
    foodState = "Cauliflower, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 24.0,
    proteinGrams = 2.01,
    carbohydrateGrams = 4.68,
    sugarGrams = 2.22,
    fatGrams = 0.27,
    saturatedFatGrams = 0.041,
    fibreGrams = 2.3,
    sodiumMg = 24.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 48.8),
    minerals = mapOf("Calcium (mg)" to 22.0, "Iron (mg)" to 0.54, "Potassium (mg)" to 193.0),
    source = "USDA SR28 NDB 11137, https://fdc.nal.usda.gov/download-datasets/",
)
