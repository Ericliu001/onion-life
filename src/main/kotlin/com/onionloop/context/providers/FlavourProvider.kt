package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.knowledge.*
import com.onionloop.knowledge.CulinaryFunction.*

internal fun ContextRequest.balanceFlavour(out: ContextResponse) = with(out) {
    val tastes = setOf(UMAMI, SWEETNESS, SALTINESS, ACIDITY, BITTERNESS, PUNGENCY, RICHNESS,
        FRAGRANCE, AROMATIC_DEPTH, TOASTED_AROMA, FRESHNESS)
    val contributions = state.foods.associate { it.item.entry.name to it.functions.intersect(tastes) }
        .filterValues { it.isNotEmpty() }
    fields["contributions"] = contributions
    val shared = tastes.mapNotNull { taste ->
        val sources = contributions.filterValues { taste in it }.keys
        if (sources.size < 2) null else "$taste from ${sources.joinToString()}. Check amounts before adding more."
    }
    if (shared.isNotEmpty()) fields["overlap"] = shared
    val pan = state.techniques.any { it in eligible && Capability.PAN in it.required }
    val advice = filter.principles(guidanceFor(decision, state.roles, pan))
    val finish = state.foods.filter { PhysicalProperty.VOLATILE_AROMATICS in it.properties }
        .mapNotNull { it.tip }
    fields["guidance"] = filter.optional(finish + advice)
    if (contributions.isEmpty()) gaps += "No recorded flavour contributions for these ingredients."
    gaps += "Function tags describe possible flavours. Their intensity depends on quantities and cooking."
}
