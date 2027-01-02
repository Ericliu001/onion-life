package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.cannedTomatoesAsSold
import com.onionloop.model.*

internal val cannedTomatoes = Ingredient(
    name = "Canned Tomatoes",
    aliases = listOf("Tinned Tomatoes"),
    category = "Vegetable",
    nutritionProfiles = listOf(cannedTomatoesAsSold),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.CAN, 400.0, "g", setOf("AU")),
        PurchaseOption(PackagingType.CAN, 14.5, "oz", setOf("US")),
    ),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Chopped preserved tomatoes",
    flavour = "Tart",
    aroma = "Fruity",
    texture = "Juicy",
    edibleParts = "Tomatoes and juice",
    preparation = "Pour with juice",
    cookingBehaviour = "Thicken as water evaporates",
    typicalQuantity = "150 g per serving",
    selection = "Undamaged can",
    storage = "Store unopened in pantry and refrigerate opened contents covered",
    precautions = "Avoid damaged cans",
    notes = "Crush larger pieces for sauces",
)
