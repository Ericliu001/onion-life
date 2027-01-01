package com.onionloop.relationships

import com.onionloop.relationships.Capability.*
import com.onionloop.relationships.CulinaryFunction.*
import com.onionloop.recipe.*

internal enum class Effort { MINIMAL, LOW, MODERATE, HIGH }
internal enum class Capability { PAN, HEAT, TURN, CUT, BOARD, BOWL, STIR, BEAT, CONVECTION, MICROWAVE, MICROWAVE_BOWL, VENT,
    POT, OVEN, OVEN_DISH, RICE_VESSEL, RICE_HEAT, CONTAINER }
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
    POT to listOf("Saucepan", "Stockpot", "Dutch Oven"),
    OVEN to listOf("Oven"),
    OVEN_DISH to listOf("Baking Tray", "Baking Dish", "Dutch Oven"),
    RICE_VESSEL to listOf("Rice Cooker", "Saucepan", "Dutch Oven"),
    RICE_HEAT to listOf("Rice Cooker", "Stovetop"),
    CONTAINER to listOf("Storage Container"),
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
    MethodKnowledge("Simmering", setOf(TENDERNESS, BODY, AROMATIC_DEPTH), Effort.LOW, setOf(POT, HEAT, STIR),
        effects = setOf(Transformation.SOFTENING)),
    MethodKnowledge("Boiling", setOf(TENDERNESS), Effort.LOW, setOf(POT, HEAT),
        effects = setOf(Transformation.SOFTENING)),
    MethodKnowledge("Baking", setOf(TOASTED_AROMA, CRUNCH), Effort.LOW, setOf(OVEN, OVEN_DISH), Effort.MINIMAL,
        setOf(Transformation.BROWNING, Transformation.SOFTENING)),
    MethodKnowledge("Rice Cooking", setOf(TENDERNESS, BODY), Effort.LOW, setOf(RICE_VESSEL, RICE_HEAT), Effort.MINIMAL,
        setOf(Transformation.SOFTENING)),
    MethodKnowledge("Cooling and Portioning", emptySet(), Effort.LOW, setOf(CONTAINER)),
    MethodKnowledge("Freezing", emptySet(), Effort.MINIMAL, setOf(CONTAINER)),
    MethodKnowledge("Thawing", emptySet(), Effort.MINIMAL, emptySet()),
)

internal fun MethodKnowledge.missing(available: List<Item>) =
    required.filter { capability -> capabilities.getValue(capability).none { it in available } }
