package com.onionloop.recipe

import org.snakeyaml.engine.v2.api.Load
import org.snakeyaml.engine.v2.api.LoadSettings
import org.snakeyaml.engine.v2.exceptions.YamlEngineException
import java.io.File

internal typealias Fields = Map<String, Any?>

internal fun scalar(value: Any?): String {
    require(value is String || value is Number || value is Boolean) { "Expected a scalar, got $value" }
    return value.toString().trim().also {
        require(it.isNotEmpty() && '\n' !in it && '\r' !in it) { "Expected a non-empty single line" }
    }
}

private fun mapping(value: Any?, label: String): Fields {
    require(value is Map<*, *>) { "Expected mapping for $label" }
    return value.entries.associate { scalar(it.key) to it.value }.also {
        require(it.size == value.size) { "Duplicate keys in $label" }
    }
}

internal fun readYaml(file: File): Fields {
    require(file.isFile && file.canRead()) { "Cannot read $file" }
    val settings = LoadSettings.builder().setLabel(file.path).setAllowDuplicateKeys(false)
        .setMaxAliasesForCollections(0).setCodePointLimit(500_000).build()
    return try {
        mapping(file.bufferedReader().use { Load(settings).loadFromReader(it) }, file.path)
    } catch (e: YamlEngineException) {
        throw IllegalArgumentException("Invalid YAML in $file: ${e.message}", e)
    }
}

private fun Fields.only(vararg allowed: String) {
    val unknown = keys - allowed.toSet()
    require(unknown.isEmpty()) { "Unknown keys: $unknown" }
}

private fun Fields.required(key: String) = scalar(requireNotNull(this[key]) { "Missing $key" })
private fun Fields.number(key: String, min: Int = 1) =
    requireNotNull(required(key).toIntOrNull()?.takeIf { it in min..100000 }) { "Invalid $key" }

private fun Fields.strings(key: String): List<String> = when (val value = this[key]) {
    null -> emptyList()
    is List<*> -> value.map(::scalar)
    else -> listOf(scalar(value))
}

private fun Fields.mapOfItems(key: String): Map<Item, String> {
    if (key !in this) return emptyMap()
    val entries = mapping(this[key], key)
    return entries.entries.associate { resolve("ingredients", it.key) to scalar(it.value) }.also {
        require(it.size == entries.size) { "Duplicate ingredient aliases in $key" }
    }
}

internal data class Step(
    val title: String, val output: String, val inputs: List<Int>, val ingredients: Map<Item, String>,
    val resources: List<Item>, val methods: List<Item>, val rules: List<Item>, val principles: List<Item>,
    val heat: String?, val instructions: List<String>, val done: String, val minutes: Int, val start: Int,
    val activeMinutes: Int? = null,
) {
    val cooking get() = methods.any { it.kind == "CookingMethod" }
    val end get() = start + minutes
}

internal data class Plan(
    val name: String, val servings: Int, val description: String?, val steps: List<Step>,
    val profiles: Map<Item, String>, val weights: Map<Item, String>,
)

internal fun parsePlan(data: Fields): Plan {
    data.only("name", "servings", "description", "steps", "profiles", "weights", "states")
    val steps = mutableListOf<Step>()
    val raw = data["steps"]
    require(raw is List<*> && raw.isNotEmpty()) { "Expected a list of steps" }
    var elapsed = 0
    for ((index, value) in raw.withIndex()) {
        val row = mapping(value, "step ${index + 1}")
        row.only("title", "output", "inputs", "ingredients", "equipment", "method", "safety", "principles",
            "heat", "instructions", "done", "minutes", "startMinute", "activeMinutes")
        fun lookup(key: String, group: String = key) = row.strings(key).map { resolve(group, it) }.distinct()
        val methods = lookup("method", "methods")
        require(methods.isNotEmpty()) { "Step ${index + 1} needs a method" }
        val start = if ("startMinute" in row) row.number("startMinute", 0) else elapsed
        val inputs = row.strings("inputs").map {
            val n = it.toIntOrNull()
            require(n != null && n in 1..index) { "Invalid earlier step $it" }
            require(steps[n - 1].end <= start) { "Step $it has not finished at minute $start" }
            n
        }
        val step = Step(
            row["title"]?.let(::scalar) ?: methods.first().entry.name,
            row.required("output"), inputs, row.mapOfItems("ingredients"),
            lookup("equipment"), methods, lookup("safety"), lookup("principles"),
            row["heat"]?.let(::scalar), row.strings("instructions"), row.required("done"),
            row.number("minutes"), start,
            if ("activeMinutes" in row) row.number("activeMinutes", 0) else null,
        )
        require(step.activeMinutes == null || step.activeMinutes <= step.minutes) {
            "Step ${index + 1} activeMinutes exceeds duration"
        }
        require(!step.cooking || step.heat != null) { "Step ${index + 1} needs heat" }
        require(step.instructions.isNotEmpty()) { "Step ${index + 1} needs instructions" }
        elapsed = maxOf(elapsed, step.end)
        steps += step
    }
    val inputs = steps.flatMap { it.inputs }
    require(inputs.sorted() == (1 until steps.size).toList()) {
        "Use every earlier output exactly once. For split portions use manual Markdown."
    }
    val profiles = data.mapOfItems("profiles").toMutableMap()
    for ((item, state) in data.mapOfItems("states")) {
        val profile = nutritionByItem[item].orEmpty().singleOrNull {
            it.name.substringAfter(", ").equals(state, ignoreCase = true)
        }
        require(profile != null && (item !in profiles || profiles[item] == profile.name)) {
            "Unknown, ambiguous or conflicting nutrition state for ${item.ref}: $state"
        }
        profiles[item] = profile.name
    }
    return Plan(data.required("name"), data.number("servings"), data["description"]?.let(::scalar),
        steps, profiles, data.mapOfItems("weights"))
}

// One unit per named appliance. A stovetop may have multiple burners.
internal fun Plan.applianceConflicts() = buildList {
    for ((index, step) in steps.withIndex()) {
        for (previous in 0 until index) {
            val other = steps[previous]
            if (step.start >= other.end || other.start >= step.end) continue
            for (resource in step.resources) {
                if (resource.kind == "Appliance" && resource.entry.name != "Stovetop" && resource in other.resources) {
                    add("Steps ${previous + 1} and ${index + 1} overlap on ${resource.ref}")
                }
            }
        }
    }
}

// A recipe consumes whole outputs. Follow only the inputs feeding this step.
internal fun Plan.ingredientsAt(number: Int): Set<Item> = buildSet {
    val pending = ArrayDeque<Int>()
    pending.add(number)
    while (pending.isNotEmpty()) {
        val step = steps[pending.removeLast() - 1]
        addAll(step.ingredients.keys)
        pending.addAll(step.inputs)
    }
}
