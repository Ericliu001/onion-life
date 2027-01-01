package com.onionloop.catalog.ingredients.leaveningagents

import com.onionloop.catalog.nutrition.leaveningagents.bakingPowderDry
import com.onionloop.model.*

internal val bakingPowder = Ingredient(
    name = "Baking Powder",
    aliases = emptyList(),
    category = "LeaveningAgent",
    nutritionProfiles = listOf(bakingPowderDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Chemical raising blend",
    flavour = "Slightly alkaline",
    aroma = "Neutral",
    texture = "Powdery",
    edibleParts = "Powder",
    preparation = "Mix evenly through dry ingredients",
    cookingBehaviour = "Releases gas in moist batter",
    typicalQuantity = "Follow formula",
    selection = "Check expiry",
    storage = "Keep dry",
    precautions = "Excess tastes bitter",
    notes = "Bake promptly after mixing",
)
