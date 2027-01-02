package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.babyCarrotsRaw
import com.onionloop.model.*

internal val babyCarrots = Ingredient(
    name = "Baby Carrots",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(babyCarrotsRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.BAG, 1.0, "lb", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Baby Carrots (loose or packaged)",
    flavour = "Fresh",
    aroma = "Vegetal",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Slice thinly and dress just before serving.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
