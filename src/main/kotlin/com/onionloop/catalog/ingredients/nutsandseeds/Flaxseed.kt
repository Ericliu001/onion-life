package com.onionloop.catalog.ingredients.nutsandseeds

import com.onionloop.catalog.nutrition.nutsandseeds.flaxseedDry
import com.onionloop.model.*

internal val flaxseed = Ingredient(
    name = "Flaxseed",
    aliases = listOf("Linseed"),
    category = "NutAndSeed",
    nutritionProfiles = listOf(flaxseedDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Flaxseed (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Nutty",
    texture = "Crunchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure before adding",
    cookingBehaviour = "Scatter over salads or toast gently for extra aroma.",
    typicalQuantity = "15 g as a topping",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
