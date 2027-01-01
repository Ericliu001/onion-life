package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val mungBeanSproutsRaw = Nutrition(
    name = "Mung Bean Sprouts, Raw",
    state = "Raw",
    foodState = "Mung beans, mature seeds, sprouted, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 30.0,
    proteinGrams = 3.04,
    carbohydrateGrams = 5.94,
    sugarGrams = 4.13,
    fatGrams = 0.18,
    saturatedFatGrams = 0.046,
    fibreGrams = 1.8,
    sodiumMg = 6.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 13.2),
    minerals = mapOf("Calcium (mg)" to 13.0, "Iron (mg)" to 0.91, "Potassium (mg)" to 149.0),
    source = "USDA SR28 NDB 11043, https://fdc.nal.usda.gov/download-datasets/",
)
