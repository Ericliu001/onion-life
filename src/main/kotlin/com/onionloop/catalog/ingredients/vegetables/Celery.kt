package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.celeryRaw
import com.onionloop.model.*

internal val celery = Ingredient(
    name = "Celery",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(celeryRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ribbed stalks",
    flavour = "Slightly bitter",
    aroma = "Herbal",
    texture = "Crunchy",
    edibleParts = "Stalks and leaves",
    preparation = "Separate and slice across ribs",
    cookingBehaviour = "Softens slowly in soups",
    typicalQuantity = "40 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Finely chop leaves for garnish",
)
