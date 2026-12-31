package com.onionloop.knowledge

import com.onionloop.knowledge.CulinaryFunction.*
import com.onionloop.context.CookingDecision
import com.onionloop.context.CookingDecision.*
import com.onionloop.recipe.resolve
import com.onionloop.model.CulinaryPrinciple

internal data class Application(
    val name: String,
    val functions: Set<CulinaryFunction>,
    val panOnly: Boolean = false,
) {
    val principle = resolve("principles", name)
    val advice = (principle.entry as CulinaryPrinciple).practicalApplications.joinToString(". ")
}

internal val applications = listOf(
    Application("Flavour Layering", setOf(FRAGRANCE, PUNGENCY), true),
    Application("Texture Contrast", setOf(CRUNCH, TENDERNESS, CREAMINESS)),
    Application("Seasoning Distribution", setOf(SALTINESS, COATING, UMAMI)),
    Application("Moisture Management", setOf(MOISTURE), true),
    Application("Maillard Reaction", setOf(PROTEIN, CARBOHYDRATE), true),
    Application("Flavour Balance", setOf(RICHNESS, ACIDITY)),
    Application("Aroma Preservation", setOf(FRESHNESS, FRAGRANCE)),
    Application("Aromatic Blooming", setOf(AROMATIC_DEPTH), true),
    Application("Flavour Concentration", setOf(MOISTURE), true),
    Application("Ingredient Sequencing", setOf(CRUNCH), true),
    Application("Surface Area", setOf(CHEWINESS)),
    Application("Emulsification", setOf(EMULSIFYING, FAT)),
    Application("Heat Management", setOf(PROTEIN), true),
    Application("Residual Heat", setOf(FRESHNESS), true),
    Application("Fond Utilisation", setOf(UMAMI), true),
)

internal fun guidance(roles: Set<CulinaryFunction>, usePan: Boolean) =
    applications.filter { rule ->
        (!rule.panOnly || usePan) && rule.functions.any(roles::contains) &&
            (rule.name != "Emulsification" || roles.containsAll(rule.functions))
    }


// Relevance depends on the operation. Preserve the unrestricted lookup for general discovery.
internal fun guidanceFor(decision: CookingDecision, roles: Set<CulinaryFunction>, usePan: Boolean): List<Application> {
    val relevant = when (decision) {
        BALANCE_FLAVOUR -> setOf("Flavour Balance", "Seasoning Distribution", "Aroma Preservation",
            "Flavour Layering", "Aromatic Blooming", "Flavour Concentration")
        PLAN_PREPARATION -> setOf("Surface Area", "Ingredient Sequencing", "Moisture Management")
        PLAN_DISH -> setOf("Texture Contrast", "Flavour Balance", "Flavour Layering")
        else -> emptySet()
    }
    return guidance(roles, usePan).filter { it.name in relevant }
}
