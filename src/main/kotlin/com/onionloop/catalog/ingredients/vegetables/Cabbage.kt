package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.cabbageRaw
import com.onionloop.model.*

internal val cabbage = Ingredient(
    name = "Cabbage",
    aliases = listOf("Green Cabbage"),
    category = "Vegetable",
    nutritionProfiles = listOf(cabbageRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Tightly packed leaves",
    flavour = "Mildly sweet",
    aroma = "Sulphurous",
    texture = "Crunchy",
    edibleParts = "Leaves",
    preparation = "Core and shred",
    cookingBehaviour = "Wilts but ribs stay firm longer",
    typicalQuantity = "100 g per serving",
    selection = "Heavy tight head",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Shred finely for slaw",
)
