package com.onionloop.catalog.nutrition.preparedmeals

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val frozenCheeseLasagnaUnprepared = Nutrition(
    name = "Frozen Cheese Lasagna, Unprepared",
    state = "Unprepared",
    foodState = "Lasagna, cheese, frozen, unprepared",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 145.0,
    proteinGrams = 5.06,
    carbohydrateGrams = 21.61,
    sugarGrams = 3.8,
    fatGrams = 4.22,
    saturatedFatGrams = 2.11,
    fibreGrams = 1.7,
    sodiumMg = 312.0,
    cholesterolMg = 11.0,
    vitamins = mapOf("C (mg)" to 1.5),
    minerals = mapOf("Calcium (mg)" to 84.0, "Iron (mg)" to 0.76, "Potassium (mg)" to 159.0),
    source = "USDA SR28 NDB 32019, https://fdc.nal.usda.gov/download-datasets/",
)
