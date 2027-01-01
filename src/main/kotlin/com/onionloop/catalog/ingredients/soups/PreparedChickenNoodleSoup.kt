package com.onionloop.catalog.ingredients.soups

import com.onionloop.catalog.nutrition.soups.preparedChickenNoodleSoupAsSold
import com.onionloop.model.*

internal val preparedChickenNoodleSoup = Ingredient(
    name = "Prepared Chicken Noodle Soup",
    aliases = emptyList(),
    category = "Soup",
    nutritionProfiles = listOf(preparedChickenNoodleSoupAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.HEAT_AND_SERVE),
    description = "Prepared Chicken Noodle Soup (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Brothy",
    texture = "Liquid",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Heat according to the package",
    cookingBehaviour = "Use as a quick soup base and taste before adding salt.",
    typicalQuantity = "One labelled serving",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Refrigerate unused portions according to the label",
)
