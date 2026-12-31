package com.onionloop.knowledge

import com.onionloop.recipe.*
import java.io.File

internal class Settings(private val options: Map<String, String>) {
    private val file = File(options["profile"] ?: "preferences.yaml")
    val profile = if ("profile" in options || file.exists()) readYaml(file) else emptyMap()

    private fun section(name: String): Map<*, *> {
        if (name !in profile) return emptyMap<String, Any>()
        return requireNotNull(profile[name] as? Map<*, *>) { "$name must be a mapping" }
    }

    val priorities get() = options["priorities"] ?: profile["priorities"]
    val targets = section("targets").entries.associate { (key, value) ->
        scalar(key) to requireNotNull(scalar(value).toDoubleOrNull()?.takeIf { it.isFinite() && it >= 0 }) {
            "Invalid target $key"
        }
    }
    private val constraints = section("constraints")
    private fun value(key: String) = options[key] ?: constraints[key]?.let(::scalar)
    fun number(key: String): Int? = value(key)?.let {
        requireNotNull(it.toIntOrNull()?.takeIf { n -> n >= 0 }) { "Expected a non-negative integer for $key" }
    }
    fun names(key: String): List<String> {
        val raw = options[key] ?: constraints[key] ?: return emptyList()
        return (if (raw is List<*>) raw.map(::scalar) else scalar(raw).split(',')).map { it.trim() }.distinct()
    }
    fun items(key: String, group: String = key) = names(key).map { resolve(group, it) }.distinct()
    fun functions(key: String) = names(key).map { enumValueOf<CulinaryFunction>(it.uppercase()) }.toSet()
    val kitchen by lazy {
        Kitchen(items("equipment"), value("strictEquipment")?.let {
            requireNotNull(it.toBooleanStrictOrNull()) { "strictEquipment must be true or false" }
        } ?: false)
    }
    val maxEffort = value("maxEffort")?.let { enumValueOf<Effort>(it.uppercase()) } ?: Effort.HIGH
    val excluded = (items("exclude", "ingredients") + when (val saved = constraints["exclude"]) {
        is List<*> -> saved.map { resolve("ingredients", scalar(it)) }
        null -> emptyList()
        else -> scalar(saved).split(',').map { resolve("ingredients", it) }
    }).distinct()
    val limits = listOf("maxIngredients", "maxActiveMinutes", "maxElapsedMinutes", "maxCookingVessels",
        "maxPrepMinutes").mapNotNull { key -> number(key)?.let { key to it } }.toMap()
}
