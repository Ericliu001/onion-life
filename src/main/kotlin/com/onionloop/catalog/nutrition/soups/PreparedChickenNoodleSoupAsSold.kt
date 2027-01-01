package com.onionloop.catalog.nutrition.soups

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val preparedChickenNoodleSoupAsSold = Nutrition(
    name = "Prepared Chicken Noodle Soup, As Sold",
    state = "As Sold",
    foodState = "Soup, chunky chicken noodle, canned, ready-to-serve",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    energyKcal = 41.0,
    proteinGrams = 3.09,
    carbohydrateGrams = 4.46,
    sugarGrams = 0.38,
    fatGrams = 1.16,
    saturatedFatGrams = 0.627,
    fibreGrams = 0.8,
    sodiumMg = 306.0,
    cholesterolMg = 5.0,
    vitamins = mapOf("C (mg)" to 0.4),
    minerals = mapOf("Calcium (mg)" to 11.0, "Iron (mg)" to 0.35, "Potassium (mg)" to 117.0),
    source = "USDA SR28 NDB 06018, https://fdc.nal.usda.gov/download-datasets/",
)
