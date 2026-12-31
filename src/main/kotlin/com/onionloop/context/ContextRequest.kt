package com.onionloop.context

import com.onionloop.context.CookingDecision.*
import com.onionloop.discovery.matchingMethods
import com.onionloop.evaluation.effortReport
import com.onionloop.knowledge.*
import com.onionloop.recipe.*
import java.io.File

internal class ContextRequest(options: Map<String, String>) {
    val settings = Settings(options)
    val decision = choice<CookingDecision>(options.getValue("decision"))
    val priorities = ContextPriority.parse(settings.priorities)
    val limit = settings.number("limit") ?: 3
    val effort by lazy { state.plan?.effortReport(settings) }
    val state: CookingState
    val filter = ContextFilter(priorities, limit)
    val eligible by lazy { matchingMethods(settings, true, state.foods.map { it.item }) }

    init {
        val plan = options["file"]?.let { parsePlan(readYaml(File(it))) }
        require(plan == null || "ingredients" !in options) { "Use either -Pfile or -Pingredients" }
        require("methods" !in options || decision in setOf(SELECT_COOKING_METHOD, PLAN_PREPARATION, PLAN_DISH, BALANCE_FLAVOUR)) {
            "$decision does not accept -Pmethods"
        }
        require(plan != null || decision !in setOf(PLAN_EXECUTION, REVIEW_RECIPE)) { "$decision requires -Pfile" }
        require("step" !in options || decision != REVIEW_RECIPE) { "REVIEW_RECIPE covers the whole recipe. Omit -Pstep." }
        state = CookingState.from(settings, plan, settings.number("step"))
        require(state.foods.isNotEmpty() || decision in setOf(PLAN_DISH, SELECT_INGREDIENTS)) {
            "$decision needs -Pingredients or -Pfile"
        }
    }
}
