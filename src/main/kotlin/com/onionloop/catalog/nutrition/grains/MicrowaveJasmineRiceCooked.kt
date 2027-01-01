package com.onionloop.catalog.nutrition.grains

import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis

internal val microwaveJasmineRiceCooked = Nutrition(
    name = "Microwave Jasmine Rice, Cooked",
    state = "Cooked",
    foodState = "Plain cooked jasmine rice pouches, as sold. Mean of two labels per 100 g. Censored values omitted.",
    referenceWeightGrams = 100.0,
    basis = NutritionBasis.REPRESENTATIVE_PRODUCT_AVERAGE,
    energyKcal = (628.0 + 699.0) / 2 / 4.184,
    proteinGrams = (2.83 + 3.8) / 2,
    carbohydrateGrams = (31.4 + 34.1) / 2,
    fatGrams = (1.0 + 1.2) / 2,
    fibreGrams = (1.19 + 1.6) / 2,
    sugarGrams = null, saturatedFatGrams = null, sodiumMg = null,
    vitamins = emptyMap(), minerals = emptyMap(),
    source = "https://www.coles.com.au/product/coles-microwave-jasmine-rice-250g-8471383 " +
        "https://www.coles.com.au/product/sunrice-microwave-jasmine-rice-pouch-250g-4854380",
)
