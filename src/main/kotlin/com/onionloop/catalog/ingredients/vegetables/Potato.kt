package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.potatoRaw
import com.onionloop.model.*

internal val potato = Ingredient(
    name = "Potato",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(potatoRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.LOOSE, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 2.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 3.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.LOOSE, 1.0, "lb", setOf("US")),
        PurchaseOption(PackagingType.BAG, 5.0, "lb", setOf("US")),
    ),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Starchy tuber",
    flavour = "Mild",
    aroma = "Earthy",
    texture = "Dense",
    edibleParts = "Tuber",
    preparation = "Scrub and dice evenly",
    cookingBehaviour = "Softens inside and crisps on dry surfaces",
    typicalQuantity = "180 g per serving",
    selection = "Firm without green patches or shoots",
    storage = "Cool dark ventilated place",
    precautions = "Avoid green or bitter potatoes",
    notes = "Floury varieties mash well",
)
