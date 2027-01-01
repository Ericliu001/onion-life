package com.onionloop.catalog.ingredients.eggs

import com.onionloop.model.*

internal val chickenEgg = Ingredient(
    name = "Chicken Egg",
    aliases = listOf("Egg"),
    category = "Egg",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Shell egg",
    flavour = "Mild",
    aroma = "Sulphurous when cooked",
    texture = "Fluid",
    edibleParts = "Yolk and white",
    preparation = "Crack into a separate bowl",
    cookingBehaviour = "Sets with heat",
    typicalQuantity = "1 egg per serving",
    selection = "Clean intact shell",
    storage = "Refrigerate",
    precautions = "Discard cracked eggs",
    notes = "Beat for a uniform texture",
)
