package com.onionloop.model

interface Prompt {
    val name: String
    fun fields(): Map<String, String>

    fun toPrompt(): String = fields().entries.joinToString("\n") { (key, value) -> "$key: $value" }
}
