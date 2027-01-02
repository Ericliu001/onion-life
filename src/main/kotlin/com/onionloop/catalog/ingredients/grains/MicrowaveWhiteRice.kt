package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.microwaveWhiteRiceCooked
import com.onionloop.model.*

internal val microwaveWhiteRice = Ingredient(
    name = "Microwave White Rice",
    aliases = listOf("Microwave Rice", "Ready Rice"),
    category = "Grain",
    nutritionProfiles = listOf(microwaveWhiteRiceCooked),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.POUCH, 250.0, "g", setOf("AU")),
    ),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.HEAT_AND_SERVE),
    description = "Microwave White Rice (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Tender when heated",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Heat according to the package",
    cookingBehaviour = "Trapped steam softens cooked grains. Break up clumps after heating.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Refrigerate unused portions according to the label",
)
