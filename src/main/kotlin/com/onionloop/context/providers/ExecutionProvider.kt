package com.onionloop.context.providers

import com.onionloop.context.*

internal fun ContextRequest.planExecution(out: ContextResponse) = with(out) {
    val plan = requireNotNull(state.plan)
    val report = requireNotNull(effort)
    fields["recipeTime"] = report.metrics.filterKeys { it.endsWith("Minutes") }
    fields["schedule"] = plan.steps.mapIndexedNotNull { index, step ->
        if (state.stepNumber != null && index + 1 != state.stepNumber) return@mapIndexedNotNull null
        val concurrent = plan.steps.indices.filter { i ->
            index != i && plan.steps[i].start < step.end && plan.steps[i].end > step.start
        }
        buildMap<String, Any?> {
            put("step", index + 1)
            put("action", step.title)
            put("startMinute", step.start)
            put("endMinute", step.end)
            put("activeMinutes", step.activeMinutes)
            put("dependencies", step.inputs.map { "$it. ${plan.steps[it - 1].output}" })
            put("resources", step.resources.map { it.entry.name })
            if (concurrent.isNotEmpty()) put("overlaps", concurrent.map { it + 1 })
            if (state.stepNumber != null) {
                if (step.ingredients.isNotEmpty()) put("add", step.ingredients.mapKeys { it.key.entry.name })
                put("instructions", step.instructions)
                step.heat?.let { put("heat", it) }
                put("done", step.done)
            }
        }
    }
    if (report.metrics["activeMinutes"] == null) gaps += "Missing active minutes prevent a full attention check."
}
