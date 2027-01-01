package com.onionloop.catalog.nutrition.mushrooms

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val shiitakeMushroomRaw = Nutrition(
    name = "Shiitake Mushroom, Raw",
    state = "Raw",
    foodState = "Mushrooms, shiitake, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 34.0,
    proteinGrams = 2.24,
    carbohydrateGrams = 6.79,
    sugarGrams = 2.38,
    fatGrams = 0.49,
    saturatedFatGrams = null,
    fibreGrams = 2.5,
    sodiumMg = 9.0,
    cholesterolMg = null,
    vitamins = mapOf(),
    minerals = mapOf("Calcium (mg)" to 2.0, "Iron (mg)" to 0.41, "Potassium (mg)" to 304.0),
    source = "USDA SR28 NDB 11238, https://fdc.nal.usda.gov/download-datasets/",
)
