package com.onionloop.catalog.nutrition.seafood

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCookedShrimpCooked = Nutrition(
    name = "Frozen Cooked Shrimp, Cooked",
    state = "Cooked",
    foodState = "Crustaceans, shrimp, mixed species, cooked, moist heat (may have been previously frozen)",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.ESTIMATED,
    energyKcal = 119.0,
    proteinGrams = 22.78,
    carbohydrateGrams = 1.52,
    sugarGrams = 0.0,
    fatGrams = 1.7,
    saturatedFatGrams = 0.521,
    fibreGrams = 0.0,
    sodiumMg = 947.0,
    cholesterolMg = 211.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 91.0, "Iron (mg)" to 0.32, "Potassium (mg)" to 170.0),
    source = "USDA SR28 NDB 15151, https://fdc.nal.usda.gov/download-datasets/",
)
