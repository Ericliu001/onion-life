package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.mintRaw
import com.onionloop.model.*

internal val mint = Ingredient(
    name = "Mint",
    aliases = emptyList(),
    category = "Herb",
    nutritionProfiles = listOf(mintRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cool leafy herb",
    flavour = "Refreshing",
    aroma = "Menthol",
    texture = "Soft",
    edibleParts = "Leaves",
    preparation = "Strip and slice",
    cookingBehaviour = "Loses aroma quickly",
    typicalQuantity = "3 g per serving",
    selection = "Bright unwilted leaves",
    storage = "Refrigerate loosely wrapped",
    precautions = "Rinse and dry before chopping",
    notes = "Tear just before serving",
)
