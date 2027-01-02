package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.tofuAsSold
import com.onionloop.model.*

internal val tofu = Ingredient(
    name = "Tofu",
    aliases = listOf("Firm Tofu"),
    category = "Legume",
    nutritionProfiles = listOf(tofuAsSold),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.PACKET, 450.0, "g", setOf("AU")),
        PurchaseOption(PackagingType.PACKET, 14.0, "oz", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Firm soybean curd",
    flavour = "Mild",
    aroma = "Beany",
    texture = "Springy",
    edibleParts = "Block",
    preparation = "Drain and pat dry before cubing",
    cookingBehaviour = "Browns on dry surfaces",
    typicalQuantity = "150 g per serving",
    selection = "Sealed chilled pack",
    storage = "Refrigerate as labelled",
    precautions = "Contains soy",
    notes = "Press for a denser bite",
)
