package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.tortillaAsSold
import com.onionloop.model.*

internal val tortilla = Ingredient(
    name = "Tortilla",
    aliases = listOf("Wrap"),
    category = "Grain",
    nutritionProfiles = listOf(tortillaAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Thin wheat flatbread",
    flavour = "Mild",
    aroma = "Toasty",
    texture = "Flexible",
    edibleParts = "Whole round",
    preparation = "Separate rounds",
    cookingBehaviour = "Softens briefly then crisps",
    typicalQuantity = "60 g per serving",
    selection = "Intact flexible rounds",
    storage = "Follow pack storage directions",
    precautions = "Check label for wheat",
    notes = "Warm before folding",
)
