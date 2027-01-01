package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.groundClovesDry
import com.onionloop.model.*

internal val groundCloves = Ingredient(
    name = "Ground Cloves",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(groundClovesDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ground Cloves (shelf-stable pack)",
    flavour = "Aromatic",
    aroma = "Warm and pungent",
    texture = "Varies with cut",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Infuse whole and remove before serving",
    cookingBehaviour = "Add in small amounts and adjust after tasting.",
    typicalQuantity = "A pinch to start",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
