package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.driedOreganoDry
import com.onionloop.model.*

internal val driedOregano = Ingredient(
    name = "Dried Oregano",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(driedOreganoDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Dried Oregano (shelf-stable pack)",
    flavour = "Aromatic",
    aroma = "Pungent herbal",
    texture = "Varies with cut",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure before adding",
    cookingBehaviour = "Add in small amounts and adjust after tasting.",
    typicalQuantity = "A pinch to start",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
