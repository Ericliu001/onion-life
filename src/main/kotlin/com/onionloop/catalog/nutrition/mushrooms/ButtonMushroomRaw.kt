package com.onionloop.catalog.nutrition.mushrooms

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val buttonMushroomRaw = Nutrition(
    name = "Button Mushroom, Raw",
    state = "Raw",
    foodState = "Mushrooms, white, raw",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 22.0,
    proteinGrams = 3.09,
    carbohydrateGrams = 3.26,
    sugarGrams = 1.98,
    fatGrams = 0.34,
    saturatedFatGrams = 0.05,
    fibreGrams = 1.0,
    sodiumMg = 5.0,
    cholesterolMg = 0.0,
    vitamins = mapOf("C (mg)" to 2.1),
    minerals = mapOf("Calcium (mg)" to 3.0, "Iron (mg)" to 0.5, "Potassium (mg)" to 318.0),
    source = "USDA SR28 NDB 11260, https://fdc.nal.usda.gov/download-datasets/",
)
