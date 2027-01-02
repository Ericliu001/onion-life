package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.spinachRaw
import com.onionloop.model.*

internal val spinach = Ingredient(
    name = "Spinach",
    aliases = listOf("Baby Spinach"),
    category = "Vegetable",
    nutritionProfiles = listOf(spinachRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.BAG, 120.0, "g", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 280.0, "g", setOf("AU")),
        PurchaseOption(PackagingType.PACKET, 5.0, "oz", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Tender leafy greens",
    flavour = "Mild",
    aroma = "Earthy",
    texture = "Soft",
    edibleParts = "Leaves and tender stems",
    preparation = "Trim tough stalks",
    cookingBehaviour = "Collapses rapidly",
    typicalQuantity = "60 g per serving",
    selection = "Crisp leaves without slime",
    storage = "Refrigerate dry",
    precautions = "Separate and rinse leaves",
    notes = "Drain before adding to fillings",
)
