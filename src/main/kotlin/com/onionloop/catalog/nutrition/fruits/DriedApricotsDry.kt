package com.onionloop.catalog.nutrition.fruits

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val driedApricotsDry = Nutrition(
    name = "Dried Apricots, Dry",
    state = "Dry",
    foodState = "Apricots, dried, sulfured, uncooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 241.0,
    proteinGrams = 3.39,
    carbohydrateGrams = 62.64,
    sugarGrams = 53.44,
    fatGrams = 0.51,
    saturatedFatGrams = 0.017,
    fibreGrams = 7.3,
    sodiumMg = 10.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 1.0),
    minerals = mapOf("Calcium (mg)" to 55.0, "Iron (mg)" to 2.66, "Potassium (mg)" to 1162.0),
    source = "USDA SR28 NDB 09032, https://fdc.nal.usda.gov/download-datasets/",
)
