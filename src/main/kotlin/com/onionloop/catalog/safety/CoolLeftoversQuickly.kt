package com.onionloop.catalog.safety

import com.onionloop.model.FoodSafetyRule

internal val coolLeftoversQuickly = FoodSafetyRule(
    name = "Cool Leftovers Quickly",
    category = "Leftovers",
    description = "Move cooked food out of the temperature danger zone quickly",
    hazard = "Bacterial growth while food cools slowly",
    applicability = "Cooked food kept for later",
    requirements = listOf(
        "Divide into small portions and cover",
        "Refrigerate or freeze within 2 hours",
        "Throw away food that has been out of the fridge for more than 4 hours in total",
    ),
    verification = "Note the time cooking finished and when containers went into the fridge",
    jurisdiction = "New South Wales, Australia",
    source = "https://www.foodauthority.nsw.gov.au/node/23948",
    lastReviewed = "2027-01-01",
)
