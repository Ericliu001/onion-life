package com.onionloop.cli

import com.onionloop.catalog.nutrition.NutritionProfiles
import com.onionloop.model.Nutrition
import java.math.BigDecimal
import java.math.RoundingMode

internal data class Total(val unit: String, val value: Double)

internal fun decimal(value: Double) = BigDecimal.valueOf(value).round(java.math.MathContext.DECIMAL64).stripTrailingZeros().toPlainString()

internal fun Plan.shoppingList(): Map<Item, Total> {
    val totals = linkedMapOf<Item, Total>()
    for (step in steps) for ((item, text) in step.ingredients) {
        val (unit, amount) = amount(text)
        val old = totals[item]
        require(old == null || old.unit == unit) { "Incompatible units for ${item.ref}" }
        val sum = (old?.value ?: 0.0) + amount
        require(sum.isFinite()) { "Amount too large for ${item.ref}" }
        totals[item] = Total(unit, sum)
    }
    return totals
}

private val nutrients = linkedMapOf<String, (Nutrition) -> Double?>(
    "Energy (kcal)" to Nutrition::energyKcal, "Protein (g)" to Nutrition::proteinGrams,
    "Carbohydrate (g)" to Nutrition::carbohydrateGrams, "Sugars (g)" to Nutrition::sugarGrams,
    "Fat (g)" to Nutrition::fatGrams, "Saturated fat (g)" to Nutrition::saturatedFatGrams,
    "Fibre (g)" to Nutrition::fibreGrams, "Sodium (mg)" to Nutrition::sodiumMg,
)

internal fun Plan.nutrition(totals: Map<Item, Total>): String = buildString {
    require(totals.keys.containsAll(profiles.keys + weights.keys)) { "Nutrition specified for unused ingredient" }
    val portions = mutableMapOf<Nutrition, Double>()
    val gaps = mutableListOf<String>()
    for ((item, total) in totals) {
        val name = item.entry.name
        val profile = profiles[item]?.let { NutritionProfiles[it] }
        if (profile != null) require(profile.name.substringBefore(',') == name) { "Wrong profile for $name" }
        val grams = weights[item]?.let {
            val (unit, mass) = amount(it)
            require(unit == "g" && total.unit != "g" && mass.isFinite()) { "Invalid weight override for $name" }
            mass
        } ?: total.value.takeIf { total.unit == "g" }
        if (profile == null) gaps += "$name needs a matching nutrition profile"
        if (grams == null) gaps += "$name needs an edible weight"
        if (profile != null && grams != null) {
            portions[profile] = grams / profile.referenceWeightGrams
            appendLine("- [NutritionProfile: ${profile.name}] — ${decimal(grams)} g")
        }
    }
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
    for ((label, read) in nutrients) {
        if (portions.keys.any { read(it) == null }) {
            appendLine("| $label | unknown | unknown |")
        } else {
            val sum = portions.entries.sumOf { (p, factor) -> read(p)!! * factor }
            appendLine("| $label | ${rounded(sum)} | ${rounded(sum / servings)} |")
        }
    }
}
