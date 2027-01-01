package com.onionloop.catalog.nutrition.preparedfoods

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenFishSticksCooked = Nutrition(
    name = "Frozen Fish Sticks, Cooked",
    state = "Cooked",
    foodState = "Fish, fish sticks, frozen, prepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 277.0,
    proteinGrams = 11.01,
    carbohydrateGrams = 21.66,
    sugarGrams = 1.65,
    fatGrams = 16.23,
    saturatedFatGrams = 3.733,
    fibreGrams = 1.5,
    sodiumMg = 402.0,
    cholesterolMg = 28.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 16.0, "Iron (mg)" to 0.84, "Potassium (mg)" to 185.0),
    source = "USDA SR28 NDB 15027, https://fdc.nal.usda.gov/download-datasets/",
)
