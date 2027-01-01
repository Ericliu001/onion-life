package com.onionloop.catalog.nutrition.nutsandseeds

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val walnutsDry = Nutrition(
    name = "Walnuts, Dry",
    state = "Dry",
    foodState = "Nuts, walnuts, english",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 654.0,
    proteinGrams = 15.23,
    carbohydrateGrams = 13.71,
    sugarGrams = 2.61,
    fatGrams = 65.21,
    saturatedFatGrams = 6.126,
    fibreGrams = 6.7,
    sodiumMg = 2.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.3),
    minerals = mapOf("Calcium (mg)" to 98.0, "Iron (mg)" to 2.91, "Potassium (mg)" to 441.0),
    source = "USDA SR28 NDB 12155, https://fdc.nal.usda.gov/download-datasets/",
)
