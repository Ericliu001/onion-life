package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val almondsDry = Nutrition(
    name = "Almonds, Dry",
    state = "Dry",
    foodState = "Nuts, almonds",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 579.0,
    proteinGrams = 21.15,
    carbohydrateGrams = 21.55,
    sugarGrams = 4.35,
    fatGrams = 49.93,
    saturatedFatGrams = 3.802,
    fibreGrams = 12.5,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 269.0, "Iron (mg)" to 3.71, "Potassium (mg)" to 733.0),
    source = "USDA SR28 NDB 12061, https://fdc.nal.usda.gov/download-datasets/",
)
