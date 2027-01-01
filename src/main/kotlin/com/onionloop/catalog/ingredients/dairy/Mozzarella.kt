package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.mozzarellaAsSold
import com.onionloop.model.*

internal val mozzarella = Ingredient(
    name = "Mozzarella",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(mozzarellaAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Stretchy melting cheese",
    flavour = "Mild",
    aroma = "Milky",
    texture = "Elastic",
    edibleParts = "Cheese",
    preparation = "Shred or tear",
    cookingBehaviour = "Becomes stretchy when hot",
    typicalQuantity = "40 g per serving",
    selection = "Sealed chilled pack within date",
    storage = "Refrigerate tightly covered",
    precautions = "Contains milk",
    notes = "Drain fresh varieties before baking",
)
