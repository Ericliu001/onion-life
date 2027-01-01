package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.model.*

internal val guacamole = Ingredient(
    name = "Guacamole",
    aliases = emptyList(),
    category = "PreparedFood",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Guacamole (chilled pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Creamy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Spread on a wrap or serve alongside crunchy vegetables.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
