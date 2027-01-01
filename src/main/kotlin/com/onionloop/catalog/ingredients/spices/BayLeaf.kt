package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.bayLeafDry
import com.onionloop.model.*

internal val bayLeaf = Ingredient(
    name = "Bay Leaf",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(bayLeafDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Bay Leaf (shelf-stable pack)",
    flavour = "Aromatic",
    aroma = "Herbal",
    texture = "Varies with cut",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Infuse whole and remove before serving",
    cookingBehaviour = "Infuses liquid slowly. Remove the whole leaf before serving.",
    typicalQuantity = "A pinch to start",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
