package com.onionloop.evaluation

import com.onionloop.knowledge.*
import com.onionloop.recipe.*

internal data class EffortReport(
    val metrics: Fields,
    val constraints: Map<String, String>,
    val warnings: List<String>,
)

internal fun Plan.effort(settings: Settings) = effortReport(settings).let {
    it.metrics + mapOf("constraints" to it.constraints, "warnings" to it.warnings)
}

internal fun Plan.effortReport(settings: Settings): EffortReport {
    val elapsed = steps.maxOf { it.end }
    val active = if (steps.all { it.activeMinutes != null }) steps.sumOf { it.activeMinutes!! } else null
    val tools = steps.flatMap { it.resources }.distinct().filterNot { it.kind == "Consumable" }
    val vessels = tools.count { it.kind == "Cookware" }
    val techniques = steps.flatMap { step -> step.methods.map { item -> methods.single { it.item == item } } }
    val warnings = applianceConflicts().toMutableList()
    for ((index, step) in steps.withIndex()) {
        warnings += settings.kitchen.issues(index + 1, step.methods, step.resources)
    }
    var attentionConflict = false
    for ((i, step) in steps.withIndex()) {
        for (j in 0 until i) {
            val other = steps[j]
            val overlap = minOf(step.end, other.end) - maxOf(step.start, other.start)
            if (overlap <= 0) continue
            val shared = step.resources.intersect(other.resources.toSet()).filter { it.kind == "Cookware" }
            if (shared.isNotEmpty()) warnings += "Steps ${j+1} and ${i+1} may compete for ${shared.map { it.ref }}"
            if ((step.activeMinutes ?: 0) + (other.activeMinutes ?: 0) > step.minutes + other.minutes - overlap) {
                attentionConflict = true
                warnings += "Steps ${j+1} and ${i+1} need simultaneous attention"
            }
        }
    }
    val counts = mapOf("maxIngredients" to shoppingList().size, "maxCookingVessels" to vessels,
        "maxElapsedMinutes" to elapsed, "maxActiveMinutes" to active)
    val checks = settings.limits.filterKeys { it in counts }.mapValues { (key, limit) ->
        counts[key]?.let { if (it > limit) "exceeds $limit" else "within $limit" } ?: "unknown"
    }
    val metrics = mapOf("elapsedMinutes" to elapsed, "activeMinutes" to active,
        "passiveMinutes" to active?.takeIf { it <= elapsed && !attentionConflict }?.let { elapsed - it },
        "ingredientCount" to counts["maxIngredients"], "cookingVesselCount" to vessels,
        "equipmentCount" to tools.size, "preparationOperations" to techniques.count { it.item.kind == "PreparationMethod" },
        "cleanupEstimate" to when {
            vessels > 1 || tools.size > 7 -> Effort.HIGH
            vessels == 1 || tools.size > 3 -> Effort.MODERATE
            else -> Effort.LOW
        }, "peakAttention" to techniques.maxOf { it.attention }, "peakEffort" to techniques.maxOf { it.effort })
    return EffortReport(metrics, checks, warnings)
}
