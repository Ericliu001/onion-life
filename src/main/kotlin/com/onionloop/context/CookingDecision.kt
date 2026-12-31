package com.onionloop.context

internal enum class CookingDecision {
    PLAN_DISH, SELECT_INGREDIENTS, SELECT_COOKING_METHOD, PLAN_PREPARATION,
    BALANCE_FLAVOUR, PLAN_EXECUTION, SIMPLIFY_RECIPE, REVIEW_RECIPE
}

internal inline fun <reified E : Enum<E>> choice(value: String): E =
    requireNotNull(enumValues<E>().find { it.name.equals(value.trim(), ignoreCase = true) }) {
        "Unknown '$value'. Choose from ${enumValues<E>().joinToString()}"
    }
