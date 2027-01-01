package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.spaghettiDry
import com.onionloop.model.*

internal val spaghetti = Ingredient(
    name = "Spaghetti",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(spaghettiDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Long wheat pasta",
    flavour = "Mild",
    aroma = "Wheaty",
    texture = "Springy",
    edibleParts = "Strands",
    preparation = "Separate strands in boiling water",
    cookingBehaviour = "Softens as it hydrates",
    typicalQuantity = "90 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Stir early to prevent sticking",
)
