package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.garlicRaw
import com.onionloop.model.*

internal val garlic = Ingredient(
    name = "Garlic",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(garlicRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.PACKET, 3.0, "each", setOf("AU", "US")),
    ),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Clustered bulb",
    flavour = "Sharp",
    aroma = "Pungent",
    texture = "Firm",
    edibleParts = "Cloves",
    preparation = "Peel and mince",
    cookingBehaviour = "Burns quickly when minced",
    typicalQuantity = "3 g per serving",
    selection = "Plump dry cloves",
    storage = "Cool dry ventilated place",
    precautions = "Wash before cutting",
    notes = "Whole cloves roast sweet",
)
