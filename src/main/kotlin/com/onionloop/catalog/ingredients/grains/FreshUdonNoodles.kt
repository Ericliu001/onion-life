package com.onionloop.catalog.ingredients.grains

import com.onionloop.model.*

internal val freshUdonNoodles = Ingredient(
    name = "Fresh Udon Noodles",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Fresh Udon Noodles (chilled pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Prepare according to the package",
    cookingBehaviour = "Separate strands as they soften and check seasoning before adding sauce.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
