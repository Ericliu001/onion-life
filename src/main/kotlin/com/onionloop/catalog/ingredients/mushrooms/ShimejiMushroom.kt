package com.onionloop.catalog.ingredients.mushrooms

import com.onionloop.model.*

internal val shimejiMushroom = Ingredient(
    name = "Shimeji Mushroom",
    aliases = emptyList(),
    category = "Mushroom",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Shimeji Mushroom (loose or packaged)",
    flavour = "Savoury",
    aroma = "Earthy",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Portion before cooking",
    cookingBehaviour = "Cook thoroughly in small batches so moisture can evaporate.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
