package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.basilRaw
import com.onionloop.model.*

internal val basil = Ingredient(
    name = "Basil",
    aliases = emptyList(),
    category = "Herb",
    nutritionProfiles = listOf(basilRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Soft broad leaves",
    flavour = "Sweet",
    aroma = "Anise-like",
    texture = "Delicate",
    edibleParts = "Leaves",
    preparation = "Tear gently",
    cookingBehaviour = "Darkens and wilts quickly",
    typicalQuantity = "5 g per serving",
    selection = "Unbruised leaves",
    storage = "Stand fresh stems in water at room temperature",
    precautions = "Rinse and dry before chopping",
    notes = "Add after cooking",
)
