package com.onionloop.model

data class Cookware(
    override val name: String,
    val description: String,
    val material: String,
    val shape: String,
    val typicalSize: String,
    val heatDistribution: String,
    val heatRetention: String,
    val usage: String,
    val limitations: String,
    val precautions: String,
    val maintenance: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "description" to description,
        "material" to material,
        "shape" to shape,
        "typicalSize" to typicalSize,
        "heatDistribution" to heatDistribution,
        "heatRetention" to heatRetention,
        "usage" to usage,
        "limitations" to limitations,
        "precautions" to precautions,
        "maintenance" to maintenance,
    )
}
