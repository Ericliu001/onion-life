package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.frozenEdamameUnprepared
import com.onionloop.model.*

internal val frozenEdamame = Ingredient(
    name = "Frozen Edamame",
    aliases = listOf("Frozen Soybeans"),
    category = "Legume",
    nutritionProfiles = listOf(frozenEdamameUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Edamame (frozen pack)",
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
