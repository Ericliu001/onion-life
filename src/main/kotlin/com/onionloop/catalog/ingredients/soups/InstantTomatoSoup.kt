package com.onionloop.catalog.ingredients.soups

import com.onionloop.model.*

internal val instantTomatoSoup = Ingredient(
    name = "Instant Tomato Soup",
    aliases = emptyList(),
    category = "Soup",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.RECONSTITUTE, PreparationRequirement.FOLLOW_PACKAGE),
    description = "Instant Tomato Soup (shelf-stable pack)",
    flavour = "Savoury",
    aroma = "Brothy",
    texture = "Liquid",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Reconstitute as directed",
    cookingBehaviour = "Measure dilution water according to the label.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Check refrigeration instructions after opening",
)
