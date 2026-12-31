package com.onionloop.model

data class Consumable(
    override val name: String,
    val description: String,
    val material: String,
    val purpose: String,
    val usage: String,
    val temperatureLimit: String,
    val limitations: String,
    val precautions: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "description" to description,
        "material" to material,
        "purpose" to purpose,
        "usage" to usage,
        "temperatureLimit" to temperatureLimit,
        "limitations" to limitations,
        "precautions" to precautions,
    )
}
