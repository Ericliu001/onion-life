package com.onionloop.cli

import com.onionloop.recipe.*
import java.math.BigDecimal
import java.math.RoundingMode

internal fun Plan.nutrition(totals: Map<Item, Total>): String = buildString {
    val result = calculateNutrition(totals)
    for ((profile, grams) in result.grams) {
        appendLine("- [NutritionProfile: ${profile.name}] — ${decimal(grams)} g")
    }
    val gaps = result.gaps
    if (gaps.isNotEmpty()) {
        appendLine("Totals unavailable. ${gaps.joinToString(". ")}.")
        return@buildString
    }
    appendLine()
    appendLine("Estimated from edible input weights, assuming all ingredients are consumed.")
    appendLine()
    appendLine("| Nutrient | Whole recipe | Per serving |")
    appendLine("|---|---:|---:|")
    fun rounded(n: Double) = BigDecimal.valueOf(n).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()
    for ((label, sum) in result.totals) {
        if (sum == null) appendLine("| $label | unknown | unknown |")
        else appendLine("| $label | ${rounded(sum)} | ${rounded(sum / servings)} |")
    }
}
