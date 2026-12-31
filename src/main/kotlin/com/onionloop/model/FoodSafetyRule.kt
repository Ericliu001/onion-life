package com.onionloop.model

data class FoodSafetyRule(
    override val name: String,
    val category: String,
    val description: String,
    val hazard: String,
    val applicability: String,
    val requirements: List<String>,
    val verification: String,
    val jurisdiction: String,
    val source: String,
    val lastReviewed: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "category" to category,
        "description" to description,
        "hazard" to hazard,
        "applicability" to applicability,
        "requirements" to requirements.joinToString("; "),
        "verification" to verification,
        "jurisdiction" to jurisdiction,
        "source" to source,
        "lastReviewed" to lastReviewed,
    )
}
