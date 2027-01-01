package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.springOnionRaw
import com.onionloop.model.*

internal val springOnion = Ingredient(
    name = "Spring Onion",
    aliases = listOf("Scallion", "Green Onion"),
    category = "Vegetable",
    nutritionProfiles = listOf(springOnionRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Slender allium",
    flavour = "Sharp",
    aroma = "Onion-like",
    texture = "Crisp",
    edibleParts = "Whites and greens",
    preparation = "Trim roots and slice",
    cookingBehaviour = "Greens wilt faster than whites",
    typicalQuantity = "15 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Reserve green tops for finishing",
)
