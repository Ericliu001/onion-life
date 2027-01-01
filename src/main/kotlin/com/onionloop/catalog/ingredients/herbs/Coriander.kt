package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.corianderRaw
import com.onionloop.model.*

internal val coriander = Ingredient(
    name = "Coriander",
    aliases = listOf("Coriander Leaves", "Cilantro", "Fresh Coriander"),
    category = "Herb",
    nutritionProfiles = listOf(corianderRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fresh leafy herb",
    flavour = "Citrusy",
    aroma = "Bright",
    texture = "Tender",
    edibleParts = "Leaves and stems",
    preparation = "Wash and chop",
    cookingBehaviour = "Wilts rapidly",
    typicalQuantity = "1 tbsp chopped",
    selection = "Bright leaves",
    storage = "Refrigerate",
    precautions = "Remove grit",
    notes = "Add leaves at the end",
)
