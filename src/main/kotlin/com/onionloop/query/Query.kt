package com.onionloop.query

import com.onionloop.model.marketCode
import com.onionloop.schema.*

internal fun Map<String, String>.required(key: String) =
    requireNotNull(get(key)?.takeIf(String::isNotBlank)) { "Missing -P$key" }

private fun String.parts(separator: Char) = split(separator).map(String::trim).also {
    require(it.none(String::isBlank)) { "Empty value in '$this'" }
}

private fun find(catalog: String, name: String): Record {
    val entries = rows(catalog)
    val matches = entries.filter { name.equals(it["name"].toString(), true) }.ifEmpty {
        entries.filter { row -> row.valuesOf("aliases").any { name.equals(it.toString(), true) } }
    }
    require(matches.isNotEmpty()) { "Unknown $catalog '$name'" }
    require(matches.size == 1) { "Ambiguous '$name'. Use a specific catalog." }
    return matches.single()
}

private fun fields(catalog: String) = rows(catalog).flatMapTo(linkedSetOf()) { it.keys }

private fun validate(catalog: String, keys: List<String>) {
    val available = fields(catalog)
    require(available.containsAll(keys)) { "Unknown fields ${keys - available}. Available: $available" }
}

internal fun describe(catalog: String) = mapOf(
    "catalog" to catalog, "kinds" to kinds(catalog), "fields" to fields(catalog),
    "relationships" to outgoing(catalog).associate { it.field to it.target },
)

internal fun query(task: String, options: Map<String, String>): Any {
    val show = task.startsWith("show")
    val source = if (show) task.removePrefix("show") else options.required("catalog")
    require("name" !in options || "names" !in options) { "Choose name or names" }
    require("field" !in options || "fields" !in options) { "Choose field or fields" }
    val relation = if (task == "related") {
        val field = options.required("relation")
        requireNotNull(outgoing(source).singleOrNull { it.field == field }) {
            "Unknown relation '$field' for $source. Use describeCatalog."
        }
    } else null
    val catalog = relation?.target ?: source
    val entries = when {
        relation != null -> {
            val names = find(source, options.required("name")).valuesOf(relation.field)
            rows(catalog).filter { it["name"] in names }
        }
        show || "name" in options -> listOf(find(source, options.required("name")))
        "names" in options -> options.required("names").parts('|').map { find(source, it) }.distinct()
        else -> rows(source)
    }
    val conditions = options["where"]?.parts(';').orEmpty().map {
        val pair = it.split('=', limit = 2).map(String::trim)
        require(pair.size == 2 && pair.all(String::isNotEmpty)) { "Expected field=value" }
        pair.first() to pair.last()
    }
    validate(catalog, conditions.map { it.first })
    val keys = options["field"]?.let { listOf(it) } ?: options["fields"]?.parts(',')
    if (keys != null) validate(catalog, keys)
    val market = options["market"]?.let {
        validate(catalog, listOf("purchaseOptions"))
        marketCode(it)
    }
    val result = entries.filter { row ->
        conditions.all { (field, value) -> row.valuesOf(field).any { value.equals(it.toString(), true) } }
    }.map { row ->
        val projected = keys?.filter { it in row }?.associateWith { row[it] } ?: row
        val selected = if (row["kind"] in kinds("Method")) {
            projected.filterValues { it !is List<*> || it.isNotEmpty() }
        } else projected
        if (market == null || "purchaseOptions" !in selected) selected else {
            val optionsForMarket = selected.valuesOf("purchaseOptions").filter { option ->
                market in ((option as Map<*, *>)["markets"] as List<*>)
            }
            selected + ("purchaseOptions" to optionsForMarket)
        }
    }
    return if (show) result.single() else result
}
