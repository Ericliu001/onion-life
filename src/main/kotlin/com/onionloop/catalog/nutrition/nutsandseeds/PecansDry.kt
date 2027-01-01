package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pecansDry = Nutrition(
    name = "Pecans, Dry",
    state = "Dry",
    foodState = "Nuts, pecans",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 691.0,
    proteinGrams = 9.17,
    carbohydrateGrams = 13.86,
    sugarGrams = 3.97,
    fatGrams = 71.97,
    saturatedFatGrams = 6.18,
    fibreGrams = 9.6,
    sodiumMg = 0.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.1),
    minerals = mapOf("Calcium (mg)" to 70.0, "Iron (mg)" to 2.53, "Potassium (mg)" to 410.0),
    source = "USDA SR28 NDB 12142, https://fdc.nal.usda.gov/download-datasets/",
)
