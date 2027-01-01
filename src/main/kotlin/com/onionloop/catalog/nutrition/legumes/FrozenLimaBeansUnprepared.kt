package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenLimaBeansUnprepared = Nutrition(
    name = "Frozen Lima Beans, Unprepared",
    state = "Unprepared",
    foodState = "Lima beans, immature seeds, frozen, baby, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 132.0,
    proteinGrams = 7.59,
    carbohydrateGrams = 25.14,
    sugarGrams = null,
    fatGrams = 0.44,
    saturatedFatGrams = 0.102,
    fibreGrams = 6.0,
    sodiumMg = 52.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 8.3),
    minerals = mapOf("Calcium (mg)" to 35.0, "Iron (mg)" to 2.21, "Potassium (mg)" to 452.0),
    source = "USDA SR28 NDB 11039, https://fdc.nal.usda.gov/download-datasets/",
)
