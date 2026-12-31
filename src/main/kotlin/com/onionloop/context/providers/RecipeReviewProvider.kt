package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.evaluation.*
import com.onionloop.knowledge.*
import com.onionloop.recipe.ingredientsAt

internal fun ContextRequest.reviewRecipe(out: ContextResponse) = with(out) {
    val plan = requireNotNull(state.plan)
    val report = requireNotNull(effort)
    fields["effort"] = report.metrics
    if (report.constraints.isNotEmpty()) fields["constraints"] = report.constraints
    val nutrition = plan.nutritionReport(settings)
    fields["nutrition"] = nutrition.filterKeys { it != "optionsToConsider" }
    if (report.metrics["activeMinutes"] == null) gaps += "Hands-on time is incomplete."
    val suggestions = plan.simplify(state.foods, settings)
    if (suggestions.isNotEmpty()) fields["simplifications"] = filter.optional(suggestions)
    val risks = plan.steps.flatMapIndexed { index, step ->
        val items = plan.ingredientsAt(index + 1)
        val techniques = state.techniques.filter { it.item in step.methods }
        state.foods.filter { it.item in items }.flatMap { food ->
            techniques.flatMap { method ->
                food.rulesFor(method).map { "Step ${index + 1}, ${food.item.entry.name}: ${it.risk} ${it.opportunity}" }
            }
        }
    }
    fields["considerations"] = filter.optional(risks)
}
