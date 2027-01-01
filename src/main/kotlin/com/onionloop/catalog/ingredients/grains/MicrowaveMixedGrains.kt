package com.onionloop.catalog.ingredients.grains

import com.onionloop.model.*

internal val microwaveMixedGrains = Ingredient(
    name = "Microwave Mixed Grains",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.HEAT_AND_SERVE),
    description = "Microwave Mixed Grains (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Tender when heated",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Heat according to the package",
    cookingBehaviour = "Trapped steam softens cooked grains. Break up clumps after heating.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Refrigerate unused portions according to the label",
)
