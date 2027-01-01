package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.zucchiniRaw
import com.onionloop.model.*

internal val zucchini = Ingredient(
    name = "Zucchini",
    aliases = listOf("Courgette"),
    category = "Vegetable",
    nutritionProfiles = listOf(zucchiniRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Tender summer squash",
    flavour = "Mild",
    aroma = "Green",
    texture = "Spongy",
    edibleParts = "Skin and flesh",
    preparation = "Trim and slice",
    cookingBehaviour = "Sheds moisture quickly",
    typicalQuantity = "100 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Brown in small batches",
)
