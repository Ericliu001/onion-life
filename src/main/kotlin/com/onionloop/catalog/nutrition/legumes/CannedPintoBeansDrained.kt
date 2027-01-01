package com.onionloop.catalog.nutrition.legumes

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val cannedPintoBeansDrained = Nutrition(
    name = "Canned Pinto Beans, Drained",
    state = "Drained",
    foodState = "Beans, pinto, canned, drained solids",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 114.0,
    proteinGrams = 6.99,
    carbohydrateGrams = 20.22,
    sugarGrams = 0.54,
    fatGrams = 0.9,
    saturatedFatGrams = 0.158,
    fibreGrams = 5.5,
    sodiumMg = 239.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 0.1),
    minerals = mapOf("Calcium (mg)" to 63.0, "Iron (mg)" to 1.33, "Potassium (mg)" to 274.0),
    source = "USDA SR28 NDB 16146, https://fdc.nal.usda.gov/download-datasets/",
)
