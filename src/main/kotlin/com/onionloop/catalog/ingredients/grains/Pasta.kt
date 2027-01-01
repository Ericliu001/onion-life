package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.pastaCooked
import com.onionloop.catalog.nutrition.grains.pastaDry
import com.onionloop.model.*

internal val pasta = Ingredient(
    name = "Pasta",
    aliases = listOf("Dried Pasta"),
    category = "Grain",
    nutritionProfiles = listOf(pastaDry, pastaCooked),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Dried wheat shapes",
    flavour = "Mild",
    aroma = "Wheaty",
    texture = "Firm",
    edibleParts = "Whole product",
    preparation = "Stir into boiling water",
    cookingBehaviour = "Softens from outside in",
    typicalQuantity = "90 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Reserve some cooking water for sauces",
)
