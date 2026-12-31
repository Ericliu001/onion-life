package com.onionloop.catalog

import com.onionloop.model.Prompt

open class Catalog<T : Prompt>(val kind: String, val plural: String, val all: List<T>) {
    val byName = all.associateBy { it.name }

    init {
        require(all.isNotEmpty()) { "$plural is empty" }
        require(byName.size == all.size) { "Duplicate name in $plural" }
        for (entry in all) {
            require(entry.name.isNotBlank() && entry.name == entry.name.trim()) { "Invalid name in $plural" }
            entry.fields().forEach { (key, value) ->
                require(value.isNotBlank() || key == "aliases") { "$kind: ${entry.name} has empty $key" }
            }
        }
    }

    operator fun get(name: String): T = requireNotNull(byName[name]) {
        "Unknown $kind '$name'. Use list$plural."
    }
}
