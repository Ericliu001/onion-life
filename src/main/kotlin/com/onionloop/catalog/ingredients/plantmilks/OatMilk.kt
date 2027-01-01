package com.onionloop.catalog.ingredients.plantmilks

import com.onionloop.model.*

internal val oatMilk = Ingredient(
    name = "Oat Milk",
    aliases = emptyList(),
    category = "PlantMilk",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Oat Milk (chilled pack)",
    flavour = "Mild",
    aroma = "Mild",
    texture = "Liquid",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Check for added sugar before using in a savoury dish.",
    typicalQuantity = "100 ml as a starting amount",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
