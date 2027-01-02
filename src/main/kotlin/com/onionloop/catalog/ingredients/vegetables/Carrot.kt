package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.carrotRaw
import com.onionloop.model.*

internal val carrot = Ingredient(
    name = "Carrot",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(carrotRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.LOOSE, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 2.0, "lb", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Orange taproot",
    flavour = "Sweet",
    aroma = "Earthy",
    texture = "Crunchy",
    edibleParts = "Root",
    preparation = "Wash, trim and slice evenly",
    cookingBehaviour = "Softens and browns at the edges",
    typicalQuantity = "150 g per side serving",
    selection = "Firm, uncracked",
    storage = "Refrigerate without tops",
    precautions = "Stabilise before slicing",
    notes = "Thin slices cook faster",
)
