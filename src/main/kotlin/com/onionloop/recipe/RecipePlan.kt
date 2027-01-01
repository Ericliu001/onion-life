package com.onionloop.recipe

import com.onionloop.relationships.CulinaryFunction
import com.onionloop.model.Ingredient
import com.onionloop.model.Nutrition
import com.onionloop.model.NutritionBasis
import com.google.gson.Strictness
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonToken
import java.io.IOException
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

// Check keys before insertion so repeated ingredients cannot silently overwrite quantities.
private fun JsonReader.readValue(depth: Int = 0): Any? {
    require(depth <= 32) { "JSON nesting too deep at $path" }
    return when (peek()) {
        JsonToken.BEGIN_OBJECT -> {
            beginObject()
            val fields = linkedMapOf<String, Any?>()
            while (hasNext()) {
                val key = nextName()
                require(key !in fields) { "Duplicate key at $path" }
                fields[key] = readValue(depth + 1)
            }
            endObject()
            fields
        }
        JsonToken.BEGIN_ARRAY -> {
            beginArray()
            val items = buildList { while (hasNext()) add(readValue(depth + 1)) }
            endArray()
            items
        }
        JsonToken.STRING, JsonToken.NUMBER -> nextString()
        JsonToken.BOOLEAN -> nextBoolean()
        JsonToken.NULL -> { nextNull(); null }
        else -> throw IllegalArgumentException("Unexpected token at $path")
    }
}

internal fun readJson(file: File): Fields {
    require(file.isFile && file.canRead()) { "Cannot read $file" }
    require(file.length() <= 500_000) { "Recipe exceeds 500,000 bytes: $file" }
    return try {
        JsonReader(file.bufferedReader()).use { reader ->
            reader.strictness = Strictness.STRICT
            val fields = mapping(reader.readValue(), file.path)
            require(reader.peek() == JsonToken.END_DOCUMENT) { "Trailing data in $file" }
            fields
        }
    } catch (e: IOException) {
        throw IllegalArgumentException("Invalid JSON in $file: ${e.message}", e)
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

// A package panel belongs to this recipe only. Omitted nutrients stay unknown.
private fun Fields.packageLabels(): Map<Item, Nutrition> {
    if ("labels" !in this) return emptyMap()
    val labels = mapping(this["labels"], "labels")
    return labels.entries.associate { (key, value) ->
        val item = resolve("ingredients", key)
        val panel = mapping(value, key)
        panel.only("reference", "state", "energyKcal", "energyKj", "proteinGrams", "carbohydrateGrams",
            "fatGrams", "saturatedFatGrams", "sugarGrams", "fibreGrams", "sodiumMg", "cholesterolMg")
        val (unit, size) = amount(panel.required("reference"))
        require(unit == "g" || unit == "ml") { "Use mass or volume for a label reference" }
        fun nutrient(name: String) = panel[name]?.let { scalar(it).toDouble() }
        require("energyKcal" !in panel || "energyKj" !in panel) { "Supply one energy unit" }
        val state = panel.required("state")
        item to Nutrition(
            name = item.entry.name, state = state, foodState = state,
            referenceWeightGrams = size.takeIf { unit == "g" }, referenceVolumeMl = size.takeIf { unit == "ml" },
            basis = NutritionBasis.PACKAGE_LABEL, source = "Recipe package label",
            energyKcal = nutrient("energyKcal") ?: nutrient("energyKj")?.div(4.184),
            proteinGrams = nutrient("proteinGrams"), carbohydrateGrams = nutrient("carbohydrateGrams"),
            sugarGrams = nutrient("sugarGrams"), fatGrams = nutrient("fatGrams"),
            saturatedFatGrams = nutrient("saturatedFatGrams"), fibreGrams = nutrient("fibreGrams"),
            sodiumMg = nutrient("sodiumMg"), cholesterolMg = nutrient("cholesterolMg"),
            vitamins = emptyMap(), minerals = emptyMap(),
        )
    }.also { require(it.size == labels.size) { "Duplicate ingredient aliases in labels" } }
}

internal data class IngredientUse(
    val item: Item,
    val quantity: String,
    val roles: Set<CulinaryFunction> = emptySet(),
    val preparation: List<Item> = emptyList(),
    val desiredOutcome: String? = null,
)

internal data class FoodState(
    val texture: List<String>,
    val temperature: String?,
    val moisture: String?,
    val appearance: String?,
) {
    fun describe() = listOfNotNull(
        texture.takeIf { it.isNotEmpty() }?.joinToString(),
        temperature, moisture, appearance
    ).joinToString(" · ")
}

private fun Fields.foodState(): FoodState? {
    if ("outputState" !in this) return null
    val state = mapping(this["outputState"], "outputState")
    state.only("texture", "temperature", "moisture", "appearance")
    fun text(key: String) = if (key in state) state.required(key) else null
    return FoodState(state.strings("texture"), text("temperature"), text("moisture"), text("appearance")).also {
        require(it.describe().isNotEmpty()) { "Empty outputState" }
    }
}

private fun Fields.ingredientUses(methods: List<Item>): List<IngredientUse> {
    if ("ingredients" !in this) return emptyList()
    val uses = mapping(this["ingredients"], "ingredients").map { (name, value) ->
        val item = resolve("ingredients", name)
        if (value !is Map<*, *>) return@map IngredientUse(item, scalar(value))
        val use = mapping(value, name)
        use.only("quantity", "roles", "preparation", "desiredOutcome")
        val roles = use.strings("roles").map { role ->
            requireNotNull(CulinaryFunction.entries.find { it.name == role }) {
                "Unknown role '$role' for $name. Query CulinaryFunction."
            }
        }.toSet()
        val preparation = use.strings("preparation").map { resolve("methods", it) }.distinct()
        require(preparation.all { it in methods && it.kind in setOf("PreparationMethod", "ProcessingMethod") }) {
            "Preparation for $name must reference preparation or processing methods in this step"
        }
        IngredientUse(item, use.required("quantity"), roles, preparation, use["desiredOutcome"]?.let(::scalar))
    }
    require(uses.distinctBy { it.item }.size == uses.size) { "Duplicate ingredient aliases in ingredients" }
    return uses
}

internal data class Step(
    val title: String, val output: String, val inputs: List<Int>, val ingredients: List<IngredientUse>,
    val resources: List<Item>, val methods: List<Item>, val rules: List<Item>, val principles: List<Item>,
    val heat: String?, val instructions: List<String>, val done: String, val minutes: Int, val start: Int,
    val activeMinutes: Int? = null,
    val outputState: FoodState? = null,
) {
    val cooking get() = methods.any { it.kind == "CookingMethod" }
    val end get() = start + minutes
}

internal data class Plan(
    val name: String, val servings: Int, val description: String?, val steps: List<Step>,
    val profiles: Map<Item, String>, val weights: Map<Item, String>,
    val labels: Map<Item, Nutrition> = emptyMap(),
)

internal fun parsePlan(data: Fields): Plan {
    data.only("name", "servings", "description", "steps", "profiles", "weights", "states", "labels")
    val steps = mutableListOf<Step>()
    val raw = data["steps"]
    require(raw is List<*> && raw.isNotEmpty()) { "Expected a list of steps" }
    var elapsed = 0
    for ((index, value) in raw.withIndex()) {
        val row = mapping(value, "step ${index + 1}")
        row.only("title", "output", "inputs", "ingredients", "equipment", "method", "safety", "principles",
            "heat", "instructions", "done", "minutes", "startMinute", "activeMinutes", "outputState")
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
            row.required("output"), inputs, row.ingredientUses(methods),
            lookup("equipment"), methods, lookup("safety"), lookup("principles"),
            row["heat"]?.let(::scalar), row.strings("instructions"), row.required("done"),
            row.number("minutes"), start,
            if ("activeMinutes" in row) row.number("activeMinutes", 0) else null,
            row.foodState(),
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
        val profile = (item.entry as Ingredient).nutritionProfiles.singleOrNull {
            it.state.equals(state, ignoreCase = true)
        }
        require(profile != null && (item !in profiles || profiles[item] == profile.name)) {
            "Unknown, ambiguous or conflicting nutrition state for ${item.ref}: $state"
        }
        profiles[item] = profile.name
    }
    return Plan(data.required("name"), data.number("servings"), data["description"]?.let(::scalar),
        steps, profiles, data.mapOfItems("weights"), data.packageLabels())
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

