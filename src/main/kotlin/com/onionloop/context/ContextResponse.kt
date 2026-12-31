package com.onionloop.context

/** Only optional choices are truncated. Constraints, precautions and gaps survive even limit=0. */
internal class ContextResponse {
    val fields = linkedMapOf<String, Any?>()
    val issues = linkedSetOf<String>()
    val precautions = linkedSetOf<String>()
    val gaps = linkedSetOf<String>()

    fun result() = buildMap<String, Any?> {
        putAll(fields)
        if (issues.isNotEmpty()) put("issues", issues)
        if (precautions.isNotEmpty()) put("precautions", precautions)
        if (gaps.isNotEmpty()) put("gaps", gaps)
    }
}
