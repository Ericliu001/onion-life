package com.onionloop.context

import com.onionloop.knowledge.CulinaryFunction
import com.onionloop.knowledge.CulinaryFunction.*
import com.onionloop.recipe.scalar

internal enum class ContextPriority(vararg functions: CulinaryFunction) {
    FLAVOUR(UMAMI, FRAGRANCE, AROMATIC_DEPTH, TOASTED_AROMA, ACIDITY, SALTINESS, SWEETNESS, FRESHNESS),
    TEXTURE(CRUNCH, CONTRAST, TENDERNESS, CREAMINESS, CHEWINESS),
    NUTRITION(PROTEIN, FIBRE, CARBOHYDRATE),
    LOW_EFFORT, SPEED, MINIMAL_CLEANUP;

    val roles = functions.toSet()

    companion object {
        fun parse(value: Any?): List<ContextPriority> {
            fun priority(key: String) = if (key.equals("cleanup", true)) MINIMAL_CLEANUP else choice<ContextPriority>(key)
            return when (value) {
                null -> emptyList()
                is Map<*, *> -> value.entries.map {
                    val level = scalar(it.value).lowercase()
                    val order = listOf("high", "medium", "low").indexOf(level)
                    require(order >= 0) { "Expected high, medium or low for ${it.key}" }
                    order to priority(scalar(it.key))
                }.sortedBy { it.first }.map { it.second }
                is List<*> -> value.map { priority(scalar(it)) }
                else -> scalar(value).split(',').map { priority(it.trim()) }
            }.distinct()
        }
    }
}
