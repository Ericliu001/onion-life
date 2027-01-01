package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.blueCheeseAsSold
import com.onionloop.model.*

internal val blueCheese = Ingredient(
    name = "Blue Cheese",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(blueCheeseAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Blue Cheese (chilled pack)",
    flavour = "Salty",
    aroma = "Milky",
    texture = "Soft",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Crumble over salads or grain bowls before serving.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
