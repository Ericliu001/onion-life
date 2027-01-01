package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.rolledOatsDry
import com.onionloop.model.*

internal val rolledOats = Ingredient(
    name = "Rolled Oats",
    aliases = listOf("Oatmeal"),
    category = "Grain",
    nutritionProfiles = listOf(rolledOatsDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Flattened oat flakes",
    flavour = "Mild",
    aroma = "Nutty",
    texture = "Chewy",
    edibleParts = "Flakes",
    preparation = "Combine with liquid",
    cookingBehaviour = "Thickens as starch hydrates",
    typicalQuantity = "50 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Allow room for bubbling",
)
