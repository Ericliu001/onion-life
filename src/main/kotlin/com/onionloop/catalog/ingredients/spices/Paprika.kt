package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.paprikaDry
import com.onionloop.model.*

internal val paprika = Ingredient(
    name = "Paprika",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(paprikaDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ground dried red peppers",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Fine",
    edibleParts = "Powder",
    preparation = "Stir into oil briefly",
    cookingBehaviour = "Colours oil red",
    typicalQuantity = "0.5 tsp per serving",
    selection = "Sealed aromatic powder",
    storage = "Keep airtight away from light and heat",
    precautions = "Avoid scorching in hot oil",
    notes = "Choose sweet paprika for mild dishes",
)
