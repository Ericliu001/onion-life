package com.onionloop.catalog.ingredients.liquids

import com.onionloop.catalog.nutrition.liquids.waterAsSold
import com.onionloop.model.*

internal val water = Ingredient(
    name = "Water",
    aliases = emptyList(),
    category = "Liquid",
    nutritionProfiles = listOf(waterAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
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
