package com.onionloop.recipe

import com.onionloop.catalog.nutrition.*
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

internal val nutritionByItem = mapOf(
    "Tomato" to listOf(tomatoRaw),
    "Carrot" to listOf(carrotRaw),
    "Chicken Egg" to listOf(chickenEggRaw),
    "White Rice" to listOf(whiteRiceCooked),
    "Canola Oil" to listOf(canolaOilPlain),
    "Soy Sauce" to listOf(soySauceShoyu),
    "Frozen Peas" to listOf(peasFrozen),
    "Spring Onion" to listOf(springOnionRaw),
    "Cucumber" to listOf(cucumberRaw),
    "Mayonnaise" to listOf(mayonnaiseRegular),
    "Canned Tuna" to listOf(tunaDrained),
).mapKeys { resolve("ingredients", it.key) }

internal data class NutritionResult(
    val grams: Map<Nutrition, Double>,
    val gaps: List<String>,
    val totals: Map<String, Double?>,
    val perServing: Map<String, Double?>,
)

internal fun Plan.calculateNutrition(totals: Map<Item, Total> = shoppingList()): NutritionResult {
    require(totals.keys.containsAll(profiles.keys + weights.keys)) { "Nutrition specified for unused ingredient" }
    val portions = mutableMapOf<Nutrition, Double>()
    val gaps = mutableListOf<String>()
    for ((item, total) in totals) {
        val name = item.entry.name
        val profile = profiles[item]?.let { NutritionProfiles[it] }
        if (profile != null) require(profile in nutritionByItem[item].orEmpty()) { "Wrong profile for $name" }
        val grams = weights[item]?.let {
            val (unit, mass) = amount(it)
            require(unit == "g" && total.unit != "g" && mass.isFinite()) { "Invalid weight override for $name" }
            mass
        } ?: total.value.takeIf { total.unit == "g" }
        if (profile == null) gaps += "$name needs a matching nutrition profile"
        if (grams == null) gaps += "$name needs an edible weight"
        if (profile != null && grams != null) {
            portions[profile] = grams
        }
    }
    val sums = nutrients.mapValues { (_, read) ->
        if (gaps.isNotEmpty() || portions.keys.any { read(it) == null }) null
        else portions.entries.sumOf { (profile, grams) -> read(profile)!! * (grams / profile.referenceWeightGrams) }
    }
    return NutritionResult(portions, gaps, sums, sums.mapValues { it.value?.div(servings) })
}
