package com.onionloop.recipe

import com.onionloop.model.Nutrition
import java.math.BigDecimal
import com.onionloop.relationships.*
import com.onionloop.model.Ingredient
import com.onionloop.model.CookingState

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
    "Energy (kJ)" to Nutrition::energyKj, "Cholesterol (mg)" to Nutrition::cholesterolMg,
    "Energy (kcal)" to Nutrition::energyKcal, "Protein (g)" to Nutrition::proteinGrams,
    "Carbohydrate (g)" to Nutrition::carbohydrateGrams, "Sugars (g)" to Nutrition::sugarGrams,
    "Fat (g)" to Nutrition::fatGrams, "Saturated fat (g)" to Nutrition::saturatedFatGrams,
    "Fibre (g)" to Nutrition::fibreGrams, "Sodium (mg)" to Nutrition::sodiumMg,
)

internal data class Portion(val profile: Nutrition, val quantity: Double, val unit: String, val estimate: String?) {
    val scale = quantity / (profile.referenceWeightGrams ?: profile.referenceVolumeMl!!)
}

internal data class NutritionResult(
    val portions: List<Portion>,
    val gaps: List<String>,
    val totals: Map<String, Double?>,
    val perServing: Map<String, Double?>,
    val knownSubtotals: Map<String, Double?>,
    val missing: Map<String, List<String>>,
)

internal fun Plan.calculateNutrition(totals: Map<Item, Total> = shoppingList()): NutritionResult {
    require(totals.keys.containsAll(profiles.keys + weights.keys + labels.keys)) { "Nutrition specified for unused ingredient" }
    require(labels.keys.none { it in profiles }) { "Choose a package label or a catalog profile for each ingredient" }
    val portions = mutableListOf<Portion>()
    val gaps = mutableListOf<String>()
    for ((item, total) in totals) {
        val name = item.entry.name
        val ingredient = item.entry as Ingredient
        val candidates = ingredient.nutritionProfiles
        val explicit = profiles[item]?.let { requested ->
            requireNotNull(candidates.singleOrNull { it.name == requested }) { "Wrong profile for $name: $requested" }
        }
        val profile = labels[item] ?: explicit ?: candidates.singleOrNull()?.takeIf {
            // Prepared weights must be requested explicitly for products sold uncooked.
            it.state !in setOf("Roasted", "Boiled", "Cooked") ||
                ingredient.cookingState == CookingState.FULLY_COOKED
        }
        val override = weights[item]?.let {
            val (unit, mass) = amount(it)
            require(unit == "g" && total.unit != "g" && profile?.referenceVolumeMl == null) { "Invalid weight override for $name" }
            mass
        }
        if (profile == null) {
            gaps += "$name needs a matching profile, state or label"
            continue
        }
        val unit = if (profile.referenceVolumeMl != null) "ml" else "g"
        val conversion = portionsByItem[item]?.takeIf {
            unit == "g" && it.unit == total.unit && it.state == profile.state && item !in labels && override == null
        }
        val value = override ?: total.value.takeIf { total.unit == unit }
            ?: conversion?.let { total.value * it.grams / it.amount }
        if (value == null) gaps += "$name needs an edible quantity in $unit"
        else portions += Portion(profile, value, unit, conversion?.source)
    }
    val missing = nutrients.mapValues { (_, read) ->
        portions.filter { read(it.profile) == null }.map { it.profile.name }
    }
    val known = nutrients.mapValues { (_, read) ->
        portions.mapNotNull { read(it.profile)?.times(it.scale) }.takeIf { it.isNotEmpty() }?.sum()?.also {
            require(it.isFinite()) { "Nutrient total too large" }
        }
    }
    val sums = known.mapValues { (key, value) -> value.takeIf { gaps.isEmpty() && missing.getValue(key).isEmpty() } }
    return NutritionResult(portions, gaps, sums, sums.mapValues { it.value?.div(servings) }, known, missing)
}
