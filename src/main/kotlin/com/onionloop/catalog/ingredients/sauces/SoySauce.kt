package com.onionloop.catalog.ingredients.sauces

import com.onionloop.model.*

internal val soySauce = Ingredient(
    name = "Soy Sauce",
    aliases = emptyList(),
    category = "Sauce",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fermented seasoning liquid",
    flavour = "Salty and savoury",
    aroma = "Fermented",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Measure separately",
    cookingBehaviour = "Salt concentrates as water evaporates",
    typicalQuantity = "1 tsp per serving",
    selection = "Check sodium content",
    storage = "Follow label after opening",
    precautions = "Contains soy and may contain wheat",
    notes = "Reduce added salt",
)
