package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val pistachiosDry = Nutrition(
    name = "Pistachios, Dry",
    state = "Dry",
    foodState = "Nuts, pistachio nuts, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 560.0,
    proteinGrams = 20.16,
    carbohydrateGrams = 27.17,
    sugarGrams = 7.66,
    fatGrams = 45.32,
    saturatedFatGrams = 5.907,
    fibreGrams = 10.6,
    sodiumMg = 1.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 5.6),
    minerals = mapOf("Calcium (mg)" to 105.0, "Iron (mg)" to 3.92, "Potassium (mg)" to 1025.0),
    source = "USDA SR28 NDB 12151, https://fdc.nal.usda.gov/download-datasets/",
)
