package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.catalog.nutrition.preparedfoods.hummusAsSold
import com.onionloop.model.*

internal val hummus = Ingredient(
    name = "Hummus",
    aliases = listOf("Houmous"),
    category = "PreparedFood",
    nutritionProfiles = listOf(hummusAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Hummus (chilled pack)",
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
