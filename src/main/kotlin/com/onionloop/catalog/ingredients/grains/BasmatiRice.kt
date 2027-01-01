package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.basmatiRiceCooked
import com.onionloop.catalog.nutrition.grains.basmatiRiceDry
import com.onionloop.model.*

internal val basmatiRice = Ingredient(
    name = "Basmati Rice",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(basmatiRiceDry, basmatiRiceCooked),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Slender long grain rice",
    flavour = "Mild",
    aroma = "Nutty",
    texture = "Fluffy",
    edibleParts = "Grains",
    preparation = "Rinse and drain",
    cookingBehaviour = "Grains lengthen as they cook",
    typicalQuantity = "75 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Drain soaked grains before measuring water",
)
