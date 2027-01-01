package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.goudaAsSold
import com.onionloop.model.*

internal val gouda = Ingredient(
    name = "Gouda",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(goudaAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Gouda (chilled pack)",
    flavour = "Rich",
    aroma = "Milky",
    texture = "Soft",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Grate or slice thinly for even melting.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
