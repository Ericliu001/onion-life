package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.chickenBreastRaw
import com.onionloop.catalog.nutrition.meats.chickenBreastRoasted
import com.onionloop.model.*

internal val chickenBreast = Ingredient(
    name = "Chicken Breast",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(chickenBreastRaw, chickenBreastRoasted),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.TRAY, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.TRAY, 1.4, "kg", setOf("AU")),
        PurchaseOption(PackagingType.TRAY, 1.13, "lb", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Lean poultry cut",
    flavour = "Mild",
    aroma = "Savoury",
    texture = "Fibrous",
    edibleParts = "Muscle",
    preparation = "Trim and portion evenly",
    cookingBehaviour = "Dries out with prolonged cooking",
    typicalQuantity = "150 g per serving",
    selection = "Intact chilled pack",
    storage = "Keep chilled",
    precautions = "Separate raw juices from ready-to-eat food",
    notes = "Check doneness with a thermometer",
)
