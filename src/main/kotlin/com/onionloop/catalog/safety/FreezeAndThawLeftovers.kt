package com.onionloop.catalog.safety

import com.onionloop.model.FoodSafetyRule

internal val freezeAndThawLeftovers = FoodSafetyRule(
    name = "Freeze and Thaw Leftovers",
    category = "Leftovers",
    description = "Freeze cooked portions for later days",
    hazard = "Bacterial growth before freezing or during thawing",
    applicability = "Cooked portions that will not be eaten within the fridge limit",
    requirements = listOf(
        "Freeze within 2 hours of cooking",
        "Use within 3 months",
        "Thaw in the fridge and use within 24 hours of thawing",
    ),
    verification = "Label with the contents and freezing date",
    jurisdiction = "New South Wales, Australia",
    source = "https://www.foodauthority.nsw.gov.au/node/23948",
    lastReviewed = "2027-01-01",
)
