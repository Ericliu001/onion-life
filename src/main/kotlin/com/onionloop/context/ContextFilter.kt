package com.onionloop.context

import com.onionloop.context.ContextPriority.*
import com.onionloop.knowledge.*

/** Lexicographic preferences. Equal choices retain catalog order. */
internal class ContextFilter(private val priorities: List<ContextPriority>, private val limit: Int) {
    private fun <T> rank(values: List<T>, key: (T, ContextPriority) -> Int): List<T> =
        priorities.asReversed().fold(values.distinct()) { rows, priority ->
            rows.sortedBy { key(it, priority) }
        }

    fun foods(values: List<IngredientKnowledge>) = rank(values) { food, priority ->
        when (priority) {
            LOW_EFFORT, SPEED -> food.prepMinutes
            MINIMAL_CLEANUP -> if (food.prepMinutes == 0) 0 else 1
            else -> -food.functions.intersect(priority.roles).size
        }
    }

    fun techniques(values: List<MethodKnowledge>) = rank(values) { method, priority ->
        when (priority) {
            LOW_EFFORT -> method.effort.ordinal
            SPEED -> 0 // Technique durations depend on portion and equipment.
            MINIMAL_CLEANUP -> method.required.size
            else -> -method.benefits.intersect(priority.roles).size
        }
    }.take(limit)

    fun principles(values: List<Application>) = rank(values) { rule, priority ->
        -rule.functions.intersect(priority.roles).size
    }.take(limit).map { it.advice }

    fun <T> optional(values: Iterable<T>) = values.distinct().take(limit)
}
