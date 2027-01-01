package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.eggplantRaw
import com.onionloop.model.*

internal val eggplant = Ingredient(
    name = "Eggplant",
    aliases = listOf("Aubergine"),
    category = "Vegetable",
    nutritionProfiles = listOf(eggplantRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Purple summer vegetable",
    flavour = "Mildly bitter",
    aroma = "Earthy",
    texture = "Spongy",
    edibleParts = "Flesh and skin",
    preparation = "Remove cap and cube",
    cookingBehaviour = "Absorbs oil then turns creamy",
    typicalQuantity = "120 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Brush with oil for even coverage",
)
