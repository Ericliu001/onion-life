package com.onionloop.relationships

import com.onionloop.relationships.Capability.*
import com.onionloop.relationships.CulinaryFunction.*
import com.onionloop.recipe.*

internal enum class Effort { MINIMAL, LOW, MODERATE, HIGH }
internal enum class Capability { PAN, HEAT, TURN, CUT, BOARD, BOWL, STIR, BEAT, CONVECTION, MICROWAVE, MICROWAVE_BOWL, VENT }
internal enum class Transformation { BROWNING, CRISPING, SOFTENING, REHEATING, SETTING, HEATING }

internal val capabilities = mapOf(
    CONVECTION to listOf("Air Fryer"),
    MICROWAVE to listOf("Microwave"),
    MICROWAVE_BOWL to listOf("Microwave Safe Bowl"),
    VENT to listOf("Microwave Cover"),
    PAN to listOf("Frying Pan", "Wok", "Dutch Oven"),
    HEAT to listOf("Stovetop"),
    TURN to listOf("Spatula", "Tongs"),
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
    private val effects: Set<Transformation> = emptySet(),
) {
    val item = resolve("methods", name)
    val transformations = if (item.kind == "CookingMethod") effects + Transformation.HEATING else effects
}

private val pan = setOf(PAN, HEAT, TURN)
internal val methods = listOf(
    MethodKnowledge("Washing", emptySet(), Effort.MINIMAL, emptySet()),
    MethodKnowledge("Slicing", setOf(CONTRAST, CRUNCH), Effort.LOW, setOf(CUT, BOARD)),
    MethodKnowledge("Whisking", setOf(EMULSIFYING, BODY), Effort.LOW, setOf(BOWL, BEAT)),
    MethodKnowledge("Mixing", setOf(COATING, CREAMINESS), Effort.MINIMAL, setOf(BOWL, STIR)),
    MethodKnowledge("Plating", setOf(CONTRAST, COLOUR), Effort.MINIMAL, emptySet()),
    MethodKnowledge("Air Frying", setOf(CRUNCH, TOASTED_AROMA), Effort.LOW, setOf(CONVECTION),
        effects = setOf(Transformation.BROWNING, Transformation.CRISPING)),
    MethodKnowledge("Microwave Steaming", setOf(TENDERNESS, MOISTURE), Effort.LOW,
        setOf(MICROWAVE, MICROWAVE_BOWL, VENT), effects = setOf(Transformation.SOFTENING)),
    MethodKnowledge("Microwave Reheating", setOf(MOISTURE), Effort.MINIMAL,
        setOf(MICROWAVE, MICROWAVE_BOWL, STIR), effects = setOf(Transformation.REHEATING)),
    MethodKnowledge("Scrambling", setOf(TENDERNESS, BODY), Effort.LOW, pan, Effort.HIGH, setOf(Transformation.SETTING)),
    MethodKnowledge("Sautéing", setOf(AROMATIC_DEPTH, TENDERNESS), Effort.LOW, pan, Effort.MODERATE,
        setOf(Transformation.BROWNING, Transformation.SOFTENING)),
    MethodKnowledge("Pan Roasting", setOf(TOASTED_AROMA, AROMATIC_DEPTH), Effort.MODERATE, pan,
        effects = setOf(Transformation.BROWNING, Transformation.SOFTENING)),
    MethodKnowledge("Stir Frying", setOf(CRUNCH, AROMATIC_DEPTH), Effort.MODERATE, pan, Effort.HIGH,
        setOf(Transformation.BROWNING, Transformation.SOFTENING)),
)

internal fun MethodKnowledge.missing(available: List<Item>) =
    required.filter { capability -> capabilities.getValue(capability).none { it in available } }
