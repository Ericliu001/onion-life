package com.onionloop.relationships

import com.onionloop.relationships.CulinaryFunction.*
import com.onionloop.recipe.resolve

internal data class Application(
    val name: String,
    val functions: Set<CulinaryFunction>,
) {
    val principle = resolve("principles", name)
}

internal val applications = listOf(
    Application("Flavour Layering", setOf(FRAGRANCE, PUNGENCY)),
    Application("Texture Contrast", setOf(CRUNCH, TENDERNESS, CREAMINESS)),
    Application("Seasoning Distribution", setOf(SALTINESS, COATING, UMAMI)),
    Application("Moisture Management", setOf(MOISTURE)),
    Application("Maillard Reaction", setOf(PROTEIN, CARBOHYDRATE)),
    Application("Flavour Balance", setOf(RICHNESS, ACIDITY)),
    Application("Aroma Preservation", setOf(FRESHNESS, FRAGRANCE)),
    Application("Aromatic Blooming", setOf(AROMATIC_DEPTH)),
    Application("Flavour Concentration", setOf(MOISTURE)),
    Application("Ingredient Sequencing", setOf(CRUNCH)),
    Application("Surface Area", setOf(CHEWINESS)),
    Application("Emulsification", setOf(EMULSIFYING, FAT)),
    Application("Heat Management", setOf(PROTEIN)),
    Application("Residual Heat", setOf(FRESHNESS)),
    Application("Fond Utilisation", setOf(UMAMI)),
)
