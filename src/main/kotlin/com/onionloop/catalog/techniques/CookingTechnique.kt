package com.onionloop.catalog.techniques

import com.onionloop.model.Technique

sealed class CookingTechnique(
    override val name: String,
    override val description: String,
    val principle: String? = null,
    val purpose: String? = null,
    val procedure: List<String> = emptyList(),
    val heatLevel: String? = null,
    val temperature: String? = null,
    val duration: String? = null,
    val flavourEffect: String? = null,
    val textureEffect: String? = null,
    val nutritionalEffect: String? = null,
    val expectedResult: String? = null,
    val completionIndicators: String? = null,
    val commonMistakes: List<String> = emptyList(),
    val precautions: String? = null,
) : Technique {
    init {
        require(description.isNotBlank()) { "Missing description for $name" }
    }

    override fun fields(): Map<String, String> = buildMap {
        put("name", name)
        put("description", description)
        principle?.let { put("principle", it) }
        purpose?.let { put("purpose", it) }
        if (procedure.isNotEmpty()) put("procedure", procedure.joinToString("; "))
        heatLevel?.let { put("heatLevel", it) }
        temperature?.let { put("temperature", it) }
        duration?.let { put("duration", it) }
        flavourEffect?.let { put("flavourEffect", it) }
        textureEffect?.let { put("textureEffect", it) }
        nutritionalEffect?.let { put("nutritionalEffect", it) }
        expectedResult?.let { put("expectedResult", it) }
        completionIndicators?.let { put("completionIndicators", it) }
        if (commonMistakes.isNotEmpty()) put("commonMistakes", commonMistakes.joinToString("; "))
        precautions?.let { put("precautions", it) }
    }
}
