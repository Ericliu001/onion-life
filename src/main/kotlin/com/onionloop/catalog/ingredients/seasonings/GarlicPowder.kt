package com.onionloop.catalog.ingredients.seasonings

import com.onionloop.catalog.nutrition.seasonings.garlicPowderDry
import com.onionloop.model.*

internal val garlicPowder = Ingredient(
    name = "Garlic Powder",
    aliases = emptyList(),
    category = "Seasoning",
    nutritionProfiles = listOf(garlicPowderDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Dried ground garlic",
    flavour = "Savoury",
    aroma = "Pungent",
    texture = "Fine",
    edibleParts = "Powder",
    preparation = "Mix into seasoning",
    cookingBehaviour = "Hydrates in sauces",
    typicalQuantity = "0.25 tsp per serving",
    selection = "Dry sealed pack",
    storage = "Keep airtight and dry",
    precautions = "Avoid scorching",
    notes = "Distinct from garlic salt",
)
