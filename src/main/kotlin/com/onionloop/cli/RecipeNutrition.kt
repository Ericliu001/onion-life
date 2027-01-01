package com.onionloop.cli

import com.onionloop.recipe.*
import com.onionloop.model.NutritionBasis
import java.math.BigDecimal
import java.math.RoundingMode

internal fun Plan.nutrition(totals: Map<Item, Total>): String = buildString {
    val result = calculateNutrition(totals)
    for ((profile, quantity, unit, estimate) in result.portions) {
        val label = if (profile.basis == NutritionBasis.PACKAGE_LABEL) "${profile.name} (package label)"
            else "[NutritionProfile: ${profile.name}]"
        val conversion = estimate?.let { " (estimated from $it)" }.orEmpty()
        appendLine("- $label — ${decimal(quantity)} $unit, ${profile.basis}$conversion")
    }
    appendLine()
    if (result.gaps.isNotEmpty()) appendLine("Totals unavailable. ${result.gaps.joinToString(". ")}.")
    appendLine("Estimates assume all edible inputs are consumed. Partial sums exclude missing values.")
    appendLine()
    appendLine("| Nutrient | Whole recipe | Per serving | Partial sum only | Missing panel values |")
    appendLine("|---|---:|---:|---:|---|")
    fun rounded(n: Double?) = n?.let {
        BigDecimal.valueOf(it).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()
    } ?: "unknown"
    for ((label, sum) in result.totals) {
        val partial = if (sum == null) rounded(result.knownSubtotals[label]) else "—"
        val missing = result.missing.getValue(label).joinToString().ifEmpty { "—" }
        appendLine("| $label | ${rounded(sum)} | ${rounded(result.perServing[label])} | $partial | $missing |")
    }
}
