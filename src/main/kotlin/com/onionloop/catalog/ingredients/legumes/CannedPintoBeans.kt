package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.cannedPintoBeansDrained
import com.onionloop.model.*

internal val cannedPintoBeans = Ingredient(
    name = "Canned Pinto Beans",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(cannedPintoBeansDrained),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Canned Pinto Beans (can or jar)",
    flavour = "Savoury",
    aroma = "Mild and earthy",
    texture = "Varies by preparation",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to drain or keep the liquid",
    cookingBehaviour = "For a thicker sauce mash a spoonful of beans.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Can or jar",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Refrigerate unused portions in a covered container",
)
