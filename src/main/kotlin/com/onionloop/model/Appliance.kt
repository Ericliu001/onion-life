package com.onionloop.model

data class Appliance(
    override val name: String,
    val description: String,
    val operatingPrinciple: String,
    val functions: List<String>,
    val settings: String,
    val temperatureRange: String,
    val usage: String,
    val limitations: String,
    val precautions: String,
    val maintenance: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "description" to description,
        "operatingPrinciple" to operatingPrinciple,
        "functions" to functions.joinToString("; "),
        "settings" to settings,
        "temperatureRange" to temperatureRange,
        "usage" to usage,
        "limitations" to limitations,
        "precautions" to precautions,
        "maintenance" to maintenance,
    )
}
