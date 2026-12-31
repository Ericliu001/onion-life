package com.onionloop.cli

import com.onionloop.catalog.Registry
import com.onionloop.catalog.measurements.MeasurementUnits
import com.onionloop.model.*
import kotlin.math.abs

private val reference = Regex("""\[([^:\[\]]+): ([^\[\]]+)]""")
private val heading = Regex("""### Step (\d+) — (.+)""")
private val quantity = Regex("""(\d+(?:\.\d+)?|\d+/\d+|[¼½¾])\s*([^\s]+)""")

internal fun amount(text: String): Pair<String, Double> {
    val (number, symbol) = requireNotNull(quantity.matchEntire(text)) {
        "Expected a numeric quantity and unit, got '$text'"
    }.destructured
    val value = when (number) {
        "¼" -> 0.25
        "½" -> 0.5
        "¾" -> 0.75
        else -> number.substringBefore('/').toDouble() / number.substringAfter('/', "1").toDouble()
    }
    require(value.isFinite() && value > 0) { "Invalid quantity: $text" }
    val unit = MeasurementUnits.all.find { it.symbol == symbol || it.name.equals(symbol, true) || symbol in it.aliases }
    require(unit != null || symbol == "each") { "Unknown unit '$symbol'. Use listMeasurementUnits or each." }
    require(unit?.dimension != "Temperature") { "Temperature is not an ingredient amount" }
    return (unit?.baseUnit ?: symbol) to value * (unit?.conversionFactor ?: 1.0)
}

private class Inventory {
    val equipment = mutableSetOf<String>()
    val ingredients = mutableMapOf<String, Double>()

    fun add(ref: String, text: String) {
        val (unit, value) = amount(text)
        val key = "$ref ($unit)"
        ingredients[key] = ingredients.getOrDefault(key, 0.0) + value
    }
}

/** Reads the restricted heading and reference syntax in workflows/recipe/template.md. */
internal fun checkRecipe(markdown: String) {
    val summary = Inventory()
    val used = Inventory()
    val outputs = mutableSetOf<String>()
    val fields = mutableSetOf<String>()
    val referenceFields = setOf("Ingredients", "Inputs", "Techniques", "Kitchen Tools", "Cookware",
        "Appliances", "Consumables", "Safety Rules", "Culinary Principles")
    val stepHeadings = mutableSetOf<String>()
    var section = ""
    var field = ""
    var step = 0
    var output = ""

    fun finishStep() {
        if (step == 0) return
        for (key in listOf("Instructions", "Completion Indicators", "Output")) {
            require(key in fields) { "Step $step needs $key" }
        }
        require("Inputs" in fields || "Ingredients" in fields) { "Step $step needs ingredients or inputs" }
        require("Techniques" in fields) { "Step $step needs a technique" }
        for (key in stepHeadings.intersect(referenceFields)) {
            require(key in fields) { "Step $step has an empty $key section" }
        }
        stepHeadings.clear()
        outputs += "[Step $step: $output]"
        fields.clear()
        output = ""
    }

    for ((i, raw) in markdown.lines().withIndex()) {
        val line = raw.trim()
        if (line.isEmpty()) continue
        val at = "Line ${i + 1}"
        when {
            line.startsWith("## ") -> {
                section = line.removePrefix("## ")
                field = ""
                continue
            }
            line.startsWith("### ") -> {
                require(section == "Steps") { "$at: expected ## Steps" }
                val match = requireNotNull(heading.matchEntire(line)) { "$at: malformed step heading" }
                finishStep()
                step++
                require(match.groupValues[1] == step.toString()) { "$at: expected Step $step" }
                field = ""
                continue
            }
            line.startsWith("#### ") -> {
                require(section == "Steps" && step > 0) { "$at: field outside a step" }
                field = line.removePrefix("#### ")
                require(stepHeadings.add(field)) { "$at: duplicate $field" }
                continue
            }
        }
        val inStep = section == "Steps"
        val inventory = if (inStep) used else summary
        if (inStep && field == "Output") {
            require(output.isEmpty() && '[' !in line) { "$at: give one plain output name" }
            output = line
        }
        if (inStep && field in listOf("Instructions", "Completion Indicators", "Output")) fields += field
        val refs = reference.findAll(line).toList()
        require(line.count { it == '[' } == refs.size && line.count { it == ']' } == refs.size) {
            "$at: malformed reference"
        }
        val slot = if (inStep) field else section
        if (inStep && slot in referenceFields) {
            require(refs.size == 1 && line.startsWith("- ${refs.single().value}")) { "$at: expected one reference in $slot" }
            fields += slot
        }
        if (!inStep && section == "Ingredients" && line !in setOf("| Ingredient | Quantity |", "|---|---|")) {
            require(refs.size == 1 && line.startsWith('|') && line.endsWith('|')) { "$at: expected ingredient table row" }
        }
        if (!inStep && section in setOf("Equipment", "Consumables")) {
            require(refs.size == 1 && line.startsWith("- ")) { "$at: expected one equipment or consumable reference" }
        }
        for (match in refs) {
            val (kind, name) = match.destructured
            val ref = match.value
            if (kind.startsWith("Step ")) {
                require(inStep && slot == "Inputs" && ref in outputs) { "$at: unknown earlier output $ref" }
                continue
            }
            val entry = requireNotNull(Registry.byKind[kind]?.byName?.get(name)) { "$at: unknown $ref" }
            val expected = when (entry) {
                is Ingredient -> "Ingredients"
                is KitchenTool -> if (inStep) "Kitchen Tools" else "Equipment"
                is Cookware -> if (inStep) "Cookware" else "Equipment"
                is Appliance -> if (inStep) "Appliances" else "Equipment"
                is Consumable -> "Consumables"
                is Technique -> "Techniques"
                is FoodSafetyRule -> "Safety Rules"
                is CulinaryPrinciple -> "Culinary Principles"
                is Nutrition -> "Nutrition"
                else -> "Measurements"
            }
            require(slot == expected) { "$at: $ref belongs in $expected" }
            when (entry) {
                is Ingredient -> {
                    val suffix = line.substringAfter(ref).trim()
                    val text = if (inStep) suffix.removePrefix("—").trim() else suffix.trim('|', ' ')
                    inventory.add(ref, text)
                }
                is KitchenTool, is Cookware, is Appliance, is Consumable -> inventory.equipment += ref
            }
        }
    }
    finishStep()
    require(step > 0 && summary.ingredients.isNotEmpty()) { "Missing steps or ingredients" }
    require(summary.equipment == used.equipment) {
        "Equipment mismatch: unused ${summary.equipment - used.equipment}, unlisted ${used.equipment - summary.equipment}"
    }
    for (key in summary.ingredients.keys + used.ingredients.keys) {
        val planned = summary.ingredients[key] ?: 0.0
        val actual = used.ingredients[key] ?: 0.0
        require(planned > 0 && actual > 0 && abs(planned - actual) < 1e-8) { "$key: listed $planned, used $actual" }
    }
}
