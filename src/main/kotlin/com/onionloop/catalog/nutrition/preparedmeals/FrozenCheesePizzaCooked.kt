package com.onionloop.catalog.nutrition.preparedmeals

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCheesePizzaCooked = Nutrition(
    name = "Frozen Cheese Pizza, Cooked",
    state = "Cooked",
    foodState = "Pizza, cheese topping, regular crust, frozen, cooked",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 268.0,
    proteinGrams = 10.36,
    carbohydrateGrams = 29.02,
    sugarGrams = 3.57,
    fatGrams = 12.28,
    saturatedFatGrams = 4.272,
    fibreGrams = 2.2,
    sodiumMg = 447.0,
    cholesterolMg = 14.0,
    vitamins = mapOf("C (mg)" to 1.2),
    minerals = mapOf("Calcium (mg)" to 179.0, "Iron (mg)" to 2.27, "Potassium (mg)" to 152.0),
    source = "USDA SR28 NDB 21224, https://fdc.nal.usda.gov/download-datasets/",
)
