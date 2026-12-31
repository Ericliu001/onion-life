package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val flavourLayering = CulinaryPrinciple(
    name = "Flavour Layering", category = "Cooking technique",
    description = "Split one ingredient across stages",
    mechanism = "Heat changes volatile aromas",
    conditions = "An aromatic is useful both cooked and fresh",
    effects = "Depth and a fresh finish",
    practicalApplications = listOf("Use one aromatic twice. Cook part early and reserve a suitable fresh portion for finishing."),
    commonMistakes = listOf("Adding all aromatics early"),
    limitations = "Reserve only ingredients suitable for eating fresh",
)
