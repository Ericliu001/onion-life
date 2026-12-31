package com.onionloop.model

data class MeasurementUnit(
    override val name: String,
    val symbol: String,
    val aliases: List<String>,
    val dimension: String,
    val definition: String,
    val baseUnit: String,
    val conversionFactor: Double?,
    val conversionOffset: Double?,
    val region: String,
    val notes: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "symbol" to symbol,
        "aliases" to aliases.joinToString("; "),
        "dimension" to dimension,
        "definition" to definition,
        "baseUnit" to baseUnit,
        "conversionFactor" to (conversionFactor?.toString() ?: "unknown"),
        "conversionOffset" to (conversionOffset?.toString() ?: "unknown"),
        "region" to region,
        "notes" to notes,
    )
}
