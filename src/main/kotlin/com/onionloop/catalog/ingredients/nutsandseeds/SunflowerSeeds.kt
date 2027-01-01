package com.onionloop.catalog.ingredients.nutsandseeds

import com.onionloop.catalog.nutrition.nutsandseeds.sunflowerSeedsDry
import com.onionloop.model.*

internal val sunflowerSeeds = Ingredient(
    name = "Sunflower Seeds",
    aliases = emptyList(),
    category = "NutAndSeed",
    nutritionProfiles = listOf(sunflowerSeedsDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Sunflower Seeds (shelf-stable pack)",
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
