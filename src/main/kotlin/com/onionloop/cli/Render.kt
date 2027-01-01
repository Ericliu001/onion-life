package com.onionloop.cli

import com.google.gson.GsonBuilder

internal fun json(value: Any) = GsonBuilder().serializeNulls().disableHtmlEscaping().create().toJson(value)

internal fun render(value: Any?, indent: String = ""): String = when (value) {
    is Map<*, *> -> if (value.isEmpty()) "none" else value.entries.joinToString("\n") { (key, entry) ->
        val nested = entry is Map<*, *> || (entry is List<*> && entry.firstOrNull() is Map<*, *>)
        "$indent$key:" + if (nested) "\n" + render(entry, "$indent  ") else " " + render(entry, indent)
    }
    is Collection<*> -> when {
        value.isEmpty() -> "none"
        value.first() is Map<*, *> -> value.joinToString("\n") { render(it, "$indent  ").replaceFirst("$indent  ", "$indent- ") }
        value.any { it.toString().length > 60 } -> value.joinToString("\n", prefix = "\n") { "$indent  - $it" }
        else -> value.joinToString()
    }
    null -> "unknown"
    else -> value.toString()
}
