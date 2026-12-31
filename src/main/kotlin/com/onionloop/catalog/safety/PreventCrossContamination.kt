package com.onionloop.catalog.safety

import com.onionloop.model.FoodSafetyRule

internal val preventCrossContamination = FoodSafetyRule(
    name = "Prevent Cross-Contamination",
    category = "Hygiene",
    description = "Separate raw and ready-to-eat preparation",
    hazard = "Transfer of contaminants",
    applicability = "Preparing raw and ready-to-eat food",
    requirements = listOf("Use separate equipment or areas, or clean thoroughly between uses"),
    verification = "Check surfaces and utensils before changing tasks",
    jurisdiction = "Australia",
    source = "https://www.foodstandards.gov.au/business/food-safety/processing-food-safely",
    lastReviewed = "2026-12-31",
)
