package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.swissCheeseAsSold
import com.onionloop.model.*

internal val swissCheese = Ingredient(
    name = "Swiss Cheese",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(swissCheeseAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Swiss Cheese (chilled pack)",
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
