package com.onionloop.knowledge

import com.onionloop.knowledge.Capability.*
import com.onionloop.knowledge.CulinaryFunction.*
import com.onionloop.recipe.*

internal enum class Effort { MINIMAL, LOW, MODERATE, HIGH }
internal enum class Capability { PAN, HEAT, TURN, CUT, BOARD, BOWL, STIR, BEAT }

internal val capabilities = mapOf(
    PAN to listOf("Frying Pan", "Wok", "Dutch Oven"),
    HEAT to listOf("Stovetop"),
    TURN to listOf("Spatula"),
    CUT to listOf("Chef's Knife"),
    BOARD to listOf("Chopping Board"),
    BOWL to listOf("Mixing Bowl", "Microwave Safe Bowl"),
    STIR to listOf("Spatula", "Ladle"),
    BEAT to listOf("Whisk"),
).mapValues { (_, names) -> names.map { resolve("equipment", it) } }

internal data class MethodKnowledge(
    val name: String,
    val benefits: Set<CulinaryFunction>,
    val effort: Effort,
    val required: Set<Capability>,
    val attention: Effort = effort,
) {
    val item = resolve("methods", name)
}

private val pan = setOf(PAN, HEAT, TURN)
internal val methods = listOf(
    MethodKnowledge("Washing", emptySet(), Effort.MINIMAL, emptySet()),
    MethodKnowledge("Slicing", setOf(CONTRAST, CRUNCH), Effort.LOW, setOf(CUT, BOARD)),
    MethodKnowledge("Whisking", setOf(EMULSIFYING, BODY), Effort.LOW, setOf(BOWL, BEAT)),
    MethodKnowledge("Mixing", setOf(COATING, CREAMINESS), Effort.MINIMAL, setOf(BOWL, STIR)),
    MethodKnowledge("Plating", setOf(CONTRAST, COLOUR), Effort.MINIMAL, emptySet()),
    MethodKnowledge("Scrambling", setOf(TENDERNESS, BODY), Effort.LOW, pan, Effort.HIGH),
    MethodKnowledge("Sautéing", setOf(AROMATIC_DEPTH, TENDERNESS), Effort.LOW, pan, Effort.MODERATE),
    MethodKnowledge("Pan Roasting", setOf(TOASTED_AROMA, AROMATIC_DEPTH), Effort.MODERATE, pan),
    MethodKnowledge("Stir Frying", setOf(CRUNCH, AROMATIC_DEPTH), Effort.MODERATE, pan, Effort.HIGH),
)

internal fun MethodKnowledge.missing(available: List<Item>) =
    required.filter { capability -> capabilities.getValue(capability).none { it in available } }
