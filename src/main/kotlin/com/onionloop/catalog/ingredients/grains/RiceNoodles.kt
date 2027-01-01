package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.riceNoodlesCooked
import com.onionloop.catalog.nutrition.grains.riceNoodlesDry
import com.onionloop.model.*

internal val riceNoodles = Ingredient(
    name = "Rice Noodles",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(riceNoodlesDry, riceNoodlesCooked),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Dried rice strands",
    flavour = "Neutral",
    aroma = "Rice-like",
    texture = "Slippery",
    edibleParts = "Strands",
    preparation = "Soak or boil as labelled",
    cookingBehaviour = "Become fragile when overcooked",
    typicalQuantity = "75 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Drain before stir-frying",
)
