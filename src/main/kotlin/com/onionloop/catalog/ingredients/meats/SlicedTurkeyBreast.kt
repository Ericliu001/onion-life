package com.onionloop.catalog.ingredients.meats

import com.onionloop.model.*

internal val slicedTurkeyBreast = Ingredient(
    name = "Sliced Turkey Breast",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Sliced Turkey Breast (chilled pack)",
    flavour = "Savoury",
    aroma = "Meaty",
    texture = "Firm",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Portion the cooked food",
    cookingBehaviour = "Slice across the grain for sandwiches or add near the end of cooking.",
    typicalQuantity = "120 g as a main",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
