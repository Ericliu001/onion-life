package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.groundCorianderDry
import com.onionloop.model.*

internal val groundCoriander = Ingredient(
    name = "Ground Coriander",
    aliases = listOf("Coriander Powder"),
    category = "Spice",
    nutritionProfiles = listOf(groundCorianderDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ground Coriander (shelf-stable pack)",
    flavour = "Aromatic",
    aroma = "Citrusy",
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
