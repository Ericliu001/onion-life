package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.fetaCheeseAsSold
import com.onionloop.model.*

internal val fetaCheese = Ingredient(
    name = "Feta Cheese",
    aliases = listOf("Fetta"),
    category = "Dairy",
    nutritionProfiles = listOf(fetaCheeseAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Feta Cheese (chilled pack)",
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
