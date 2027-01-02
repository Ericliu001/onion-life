package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.whiteRiceDry
import com.onionloop.catalog.nutrition.whiteRiceCooked
import com.onionloop.model.*

internal val whiteRice = Ingredient(
    name = "White Rice",
    aliases = listOf("Rice"),
    category = "Grain",
    nutritionProfiles = listOf(whiteRiceCooked, whiteRiceDry),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.BAG, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 2.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 2.0, "lb", setOf("US")),
    ),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Polished rice grains",
    flavour = "Mild",
    aroma = "Starchy",
    texture = "Tender",
    edibleParts = "Grains",
    preparation = "Rinse as directed and drain",
    cookingBehaviour = "Absorbs water and swells",
    typicalQuantity = "75 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Water needs vary by variety",
)
