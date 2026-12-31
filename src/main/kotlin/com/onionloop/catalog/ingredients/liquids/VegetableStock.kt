package com.onionloop.catalog.ingredients.liquids

import com.onionloop.model.Ingredient

internal val vegetableStock = Ingredient(
    name = "Vegetable Stock",
    aliases = listOf("Vegetable Broth"),
    category = "Liquid",
    description = "Vegetable infusion",
    flavour = "Savoury",
    aroma = "Herbal",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Measure prepared stock",
    cookingBehaviour = "Flavour intensifies on reduction",
    typicalQuantity = "250 ml per serving",
    selection = "Sealed carton or can",
    storage = "Refrigerate after opening as labelled",
    precautions = "Check label for allergens",
    notes = "Choose low salt for reductions",
)
