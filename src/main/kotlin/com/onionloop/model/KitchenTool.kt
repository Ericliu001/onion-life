package com.onionloop.model

data class KitchenTool(
    override val name: String,
    val category: String,
    val description: String,
    val purpose: String,
    val usage: String,
    val limitations: String,
    val precautions: String,
    val maintenance: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "category" to category,
        "description" to description,
        "purpose" to purpose,
        "usage" to usage,
        "limitations" to limitations,
        "precautions" to precautions,
        "maintenance" to maintenance,
    )
}
