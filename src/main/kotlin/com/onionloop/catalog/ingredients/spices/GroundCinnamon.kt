package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.groundCinnamonDry
import com.onionloop.model.*

internal val groundCinnamon = Ingredient(
    name = "Ground Cinnamon",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(groundCinnamonDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Powdered bark",
    flavour = "Sweet",
    aroma = "Warm",
    texture = "Fine",
    edibleParts = "Powder",
    preparation = "Mix with dry ingredients",
    cookingBehaviour = "Infuses warm liquids",
    typicalQuantity = "0.25 tsp per serving",
    selection = "Sealed aromatic powder",
    storage = "Keep airtight away from light and heat",
    precautions = "Avoid scorching in hot oil",
    notes = "Whisk well to avoid clumps",
)
