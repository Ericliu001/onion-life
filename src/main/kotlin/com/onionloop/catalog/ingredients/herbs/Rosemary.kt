package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.rosemaryRaw
import com.onionloop.model.*

internal val rosemary = Ingredient(
    name = "Rosemary",
    aliases = emptyList(),
    category = "Herb",
    nutritionProfiles = listOf(rosemaryRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Woody herb",
    flavour = "Resinous",
    aroma = "Pine",
    texture = "Needle-like",
    edibleParts = "Leaves",
    preparation = "Strip and mince",
    cookingBehaviour = "Infuses slowly during roasting",
    typicalQuantity = "1 g per serving",
    selection = "Bright unwilted leaves",
    storage = "Refrigerate loosely wrapped",
    precautions = "Rinse and dry before chopping",
    notes = "Remove woody stems",
)
