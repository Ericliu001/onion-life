package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.groundBeefRaw
import com.onionloop.model.*

internal val groundBeef = Ingredient(
    name = "Ground Beef",
    aliases = listOf("Beef Mince", "Minced Beef"),
    category = "Meat",
    nutritionProfiles = listOf(groundBeefRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.TRAY, 500.0, "g", setOf("AU")),
        PurchaseOption(PackagingType.TRAY, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.TRAY, 1.0, "lb", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Minced beef",
    flavour = "Rich",
    aroma = "Meaty",
    texture = "Crumbly",
    edibleParts = "Meat",
    preparation = "Break up with a spatula",
    cookingBehaviour = "Releases fat as it browns",
    typicalQuantity = "125 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Cook in batches to avoid steaming",
)
