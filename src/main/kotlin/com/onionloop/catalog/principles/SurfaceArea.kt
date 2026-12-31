package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val surfaceArea = CulinaryPrinciple(
    name = "Surface Area", category = "Cooking technique",
    description = "Adjust cut size",
    mechanism = "Thin pieces have shorter heat paths",
    conditions = "Firm ingredients need faster cooking",
    effects = "Faster softening",
    practicalApplications = listOf("Slice firm ingredients thinly if shorter cooking offsets the extra knife work."),
    commonMistakes = listOf("Uneven cuts"),
    limitations = "Extra cutting costs time",
)
