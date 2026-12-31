package com.onionloop.model

data class Technique(
    override val name: String,
    val category: String,
    val description: String,
    val principle: String,
    val purpose: String,
    val procedure: List<String>,
    val heatLevel: String,
    val temperature: String,
    val duration: String,
    val flavourEffect: String,
    val textureEffect: String,
    val nutritionalEffect: String,
    val expectedResult: String,
    val completionIndicators: String,
    val commonMistakes: List<String>,
    val precautions: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "category" to category,
        "description" to description,
        "principle" to principle,
        "purpose" to purpose,
        "procedure" to procedure.joinToString("; "),
        "heatLevel" to heatLevel,
        "temperature" to temperature,
        "duration" to duration,
        "flavourEffect" to flavourEffect,
        "textureEffect" to textureEffect,
        "nutritionalEffect" to nutritionalEffect,
        "expectedResult" to expectedResult,
        "completionIndicators" to completionIndicators,
        "commonMistakes" to commonMistakes.joinToString("; "),
        "precautions" to precautions,
    )
}
