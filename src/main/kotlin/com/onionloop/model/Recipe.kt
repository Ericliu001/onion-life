package com.onionloop.model

enum class Leftovers { EAT_FRESH, FRIDGE, FREEZES }
enum class PlanningRole { COMPLETE_MEAL, BASE, SIDE, PANTRY_MEAL }

/** Planning facts about a recipe file. Quantities and steps stay in the file. */
data class Recipe(
    override val name: String,
    val file: String,
    val portions: Int,
    val totalMinutes: Int,
    val planningRole: PlanningRole,
    val perishables: List<String>,
    val leftovers: Leftovers,
    val leftoverTip: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "file" to file,
        "portions" to portions.toString(),
        "totalMinutes" to totalMinutes.toString(),
        "planningRole" to planningRole.name,
        "perishables" to perishables.joinToString("; ").ifEmpty { "none" },
        "leftovers" to leftovers.name,
        "leftoverTip" to leftoverTip,
    )
}
