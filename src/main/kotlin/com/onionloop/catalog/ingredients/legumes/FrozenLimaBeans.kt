package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.frozenLimaBeansUnprepared
import com.onionloop.model.*

internal val frozenLimaBeans = Ingredient(
    name = "Frozen Lima Beans",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(frozenLimaBeansUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Lima Beans (frozen pack)",
    flavour = "Savoury",
    aroma = "Mild and earthy",
    texture = "Firm",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Cook as directed and scatter over a grain bowl.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
