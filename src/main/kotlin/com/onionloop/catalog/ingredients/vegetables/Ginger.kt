package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.gingerRaw
import com.onionloop.model.*

internal val ginger = Ingredient(
    name = "Ginger",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(gingerRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Knobbly rhizome",
    flavour = "Hot",
    aroma = "Citrusy",
    texture = "Fibrous",
    edibleParts = "Rhizome",
    preparation = "Scrub and grate",
    cookingBehaviour = "Heat mellows its bite",
    typicalQuantity = "5 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Cut across fibres for fine strips",
)
