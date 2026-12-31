package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val fondUtilisation = CulinaryPrinciple(
    name = "Fond Utilisation", category = "Cooking technique",
    description = "Recover browned residue",
    mechanism = "Liquid dissolves flavour compounds from the pan",
    conditions = "Brown residue remains after searing",
    effects = "Deeper pan sauce",
    practicalApplications = listOf("Loosen browned bits with a little of the recipe liquid in the same pan."),
    commonMistakes = listOf("Using burnt residue"),
    limitations = "Avoid adding liquid to pooled hot fat",
)
