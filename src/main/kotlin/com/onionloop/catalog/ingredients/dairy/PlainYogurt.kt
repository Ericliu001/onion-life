package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.plainYogurtAsSold
import com.onionloop.model.*

internal val plainYogurt = Ingredient(
    name = "Plain Yogurt",
    aliases = listOf("Plain Yoghurt"),
    category = "Dairy",
    nutritionProfiles = listOf(plainYogurtAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Plain Yogurt (chilled pack)",
    flavour = "Savoury",
    aroma = "Milky",
    texture = "Soft",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Spoon over toast or fold into a filling.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
