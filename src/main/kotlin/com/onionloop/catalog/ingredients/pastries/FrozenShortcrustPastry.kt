package com.onionloop.catalog.ingredients.pastries

import com.onionloop.catalog.nutrition.pastries.frozenShortcrustPastryUnprepared
import com.onionloop.model.*

internal val frozenShortcrustPastry = Ingredient(
    name = "Frozen Shortcrust Pastry",
    aliases = listOf("Frozen Pie Crust"),
    category = "Pastry",
    nutritionProfiles = listOf(frozenShortcrustPastryUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Frozen Shortcrust Pastry (frozen pack)",
    flavour = "Rich",
    aroma = "Mild before baking",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Follow thawing instructions before cooking",
    cookingBehaviour = "Keep dough cold while shaping and bake as directed.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
