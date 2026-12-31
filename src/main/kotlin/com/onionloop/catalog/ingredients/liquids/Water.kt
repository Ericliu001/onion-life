package com.onionloop.catalog.ingredients.liquids

import com.onionloop.model.Ingredient

internal val water = Ingredient(
    name = "Water",
    aliases = emptyList(),
    category = "Liquid",
    description = "Potable water",
    flavour = "Neutral",
    aroma = "Odourless",
    texture = "Fluid",
    edibleParts = "Liquid",
    preparation = "Measure by volume",
    cookingBehaviour = "Evaporates as steam",
    typicalQuantity = "As required",
    selection = "Drinking quality",
    storage = "Keep covered",
    precautions = "Steam can scald",
    notes = "Add gradually",
)
