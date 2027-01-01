package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.silkenTofuAsSold
import com.onionloop.model.*

internal val silkenTofu = Ingredient(
    name = "Silken Tofu",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(silkenTofuAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Silken Tofu (chilled pack)",
    flavour = "Savoury",
    aroma = "Mild and earthy",
    texture = "Varies by preparation",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Prepare according to the package",
    cookingBehaviour = "Simmer gently in a seasoned broth.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
