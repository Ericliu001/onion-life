package com.onionloop.catalog.ingredients.leaveningagents

import com.onionloop.catalog.nutrition.leaveningagents.bakingSodaDry
import com.onionloop.model.*

internal val bakingSoda = Ingredient(
    name = "Baking Soda",
    aliases = listOf("Bicarbonate of Soda", "Bicarb Soda"),
    category = "LeaveningAgent",
    nutritionProfiles = listOf(bakingSodaDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Sodium bicarbonate",
    flavour = "Alkaline",
    aroma = "Odourless",
    texture = "Fine",
    edibleParts = "Powder",
    preparation = "Distribute evenly in flour",
    cookingBehaviour = "Releases gas with acid and moisture",
    typicalQuantity = "0.125 tsp per serving",
    selection = "Dry pack within date",
    storage = "Keep airtight and dry",
    precautions = "Measure accurately",
    notes = "Excess leaves a soapy taste",
)
