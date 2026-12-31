package com.onionloop.recipe

import com.onionloop.catalog.measurements.MeasurementUnits

private val quantity = Regex("""(\d+(?:\.\d+)?|\d+/\d+|[¼½¾])\s*([^\s]+)""")

internal fun amount(text: String): Pair<String, Double> {
    val (number, symbol) = requireNotNull(quantity.matchEntire(text)) {
        "Expected a numeric quantity and unit, got '$text'"
    }.destructured
    val value = when (number) {
        "¼" -> 0.25
        "½" -> 0.5
        "¾" -> 0.75
        else -> number.substringBefore('/').toDouble() / number.substringAfter('/', "1").toDouble()
    }
    require(value.isFinite() && value > 0) { "Invalid quantity: $text" }
    val unit = MeasurementUnits.all.find { it.symbol == symbol || it.name.equals(symbol, true) || symbol in it.aliases }
    require(unit != null || symbol == "each") { "Unknown unit '$symbol'. Use listMeasurementUnits or each." }
    require(unit?.dimension != "Temperature") { "Temperature is not an ingredient amount" }
    return (unit?.baseUnit ?: symbol) to value * (unit?.conversionFactor ?: 1.0)
}
