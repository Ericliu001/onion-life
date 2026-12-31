package com.onionloop.model

data class CulinaryPrinciple(
    override val name: String,
    val category: String,
    val description: String,
    val mechanism: String,
    val conditions: String,
    val effects: String,
    val practicalApplications: List<String>,
    val commonMistakes: List<String>,
    val limitations: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "category" to category,
        "description" to description,
        "mechanism" to mechanism,
        "conditions" to conditions,
        "effects" to effects,
        "practicalApplications" to practicalApplications.joinToString("; "),
        "commonMistakes" to commonMistakes.joinToString("; "),
        "limitations" to limitations,
    )
}
