package com.onionloop.catalog.nutrition.meats

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val porkTenderloinRaw = Nutrition(
    name = "Pork Tenderloin, Raw",
    state = "Raw",
    foodState = "Pork, fresh, loin, tenderloin, separable lean only, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 109.0,
    proteinGrams = 20.95,
    carbohydrateGrams = 0.0,
    sugarGrams = 0.0,
    fatGrams = 2.17,
    saturatedFatGrams = 0.698,
    fibreGrams = 0.0,
    sodiumMg = 53.0,
    cholesterolMg = 65.0,
    vitamins = mapOf("C (mg)" to 0.0),
    minerals = mapOf("Calcium (mg)" to 5.0, "Iron (mg)" to 0.98, "Potassium (mg)" to 399.0),
    source = "USDA SR28 NDB 10060, https://fdc.nal.usda.gov/download-datasets/",
)
