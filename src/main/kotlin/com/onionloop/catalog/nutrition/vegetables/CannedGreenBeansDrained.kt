package com.onionloop.catalog.nutrition.vegetables

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedGreenBeansDrained = Nutrition(
    name = "Canned Green Beans, Drained",
    state = "Drained",
    foodState = "Beans, snap, green, canned, regular pack, drained solids",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 22.0,
    proteinGrams = 1.12,
    carbohydrateGrams = 4.32,
    sugarGrams = 0.78,
    fatGrams = 0.46,
    saturatedFatGrams = 0.103,
    fibreGrams = 1.9,
    sodiumMg = 230.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.8),
    minerals = mapOf("Calcium (mg)" to 38.0, "Iron (mg)" to 1.06, "Potassium (mg)" to 96.0),
    source = "USDA SR28 NDB 11056, https://fdc.nal.usda.gov/download-datasets/",
)
