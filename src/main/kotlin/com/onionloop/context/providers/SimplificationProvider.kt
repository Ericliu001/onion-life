package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.discovery.simplifications
import com.onionloop.evaluation.simplify

internal fun ContextRequest.simplifyRecipe(out: ContextResponse) = with(out) {
    val plan = state.plan
    val suggestions = if (plan != null && state.step == null) {
        fields["effort"] = requireNotNull(effort).metrics
        plan.simplify(state.foods, settings)
    } else {
        simplifications(state.foods, settings) + state.foods.mapNotNull { it.tip }
    }
    fields["suggestions"] = filter.optional(suggestions)
}
