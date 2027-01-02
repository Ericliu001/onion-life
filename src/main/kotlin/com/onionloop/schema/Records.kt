package com.onionloop.schema

import com.google.gson.GsonBuilder
import com.google.gson.ToNumberPolicy
import com.google.gson.reflect.TypeToken
import com.onionloop.model.Appliance
import com.onionloop.model.Ingredient
import com.onionloop.model.Technique
import com.onionloop.recipe.Item
import com.onionloop.recipe.items
import com.onionloop.recipe.resolve
import com.onionloop.relationships.*
import java.io.File

internal typealias Record = Map<String, Any?>

private val gson = GsonBuilder().serializeNulls().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create()
private val recordType = object : TypeToken<Record>() {}

// Preserve native lists, numeric values and nulls instead of parsing formatted prompts.
private fun fields(value: Any): Record = gson.fromJson(gson.toJsonTree(value), recordType)
private fun Iterable<Enum<*>>.names() = map { it.name }
private fun Iterable<Item>.equipmentNames() = map { it.entry.name }

private val planningByItem = planning.associateBy { it.item }

private val details = buildMap<Item, Record> {
    for (food in ingredients) put(food.item, mapOf(
        "functions" to food.functions.names(),
        "properties" to food.properties.names(),
        "prepMinutes" to food.prepMinutes,
        "tip" to food.tip,
        "portion" to portionsByItem[food.item]?.let { fields(it) },
    ) + planningByItem.getValue(food.item).let { plan -> mapOf(
        "keeps" to plan.keeps.name,
        "keepsOpened" to plan.keepsOpened.name,
        "freezing" to plan.freezing.name,
        "soldAs" to plan.soldAs,
        "afterOpening" to plan.afterOpening,
        "freezingTip" to plan.freezingTip,
        "useUp" to plan.useUp,
        "cookedYield" to plan.cookedYield,
    ) })
    for (method in methods) put(method.item, mapOf(
        "benefits" to method.benefits.names(),
        "effort" to method.effort.name,
        "attention" to method.attention.name,
        "transformations" to method.transformations.names(),
        "required" to method.required.names(),
        "alternative" to listOfNotNull(method.alternative).names(),
        "equipment" to (method.required + listOfNotNull(method.alternative))
            .flatMap { capabilities.getValue(it) }.distinct().equipmentNames(),
    ))
    for (application in applications) put(application.principle, mapOf("functions" to application.functions.names()))
}

private fun record(kind: String, name: String): Record = mapOf("kind" to kind, "name" to name)

internal val records = buildList {
    for (item in items) {
        val entry = item.entry
        val attributes = when (entry) {
            is Appliance -> fields(entry) + ("functions" to entry.functions.map { it.name })
            is Technique -> fields(entry).filterValues { it != null }
            else -> fields(entry)
        }
        val row = mapOf("kind" to item.kind) + attributes + details[item].orEmpty()
        // Keep the query relation compact. Follow it with related for full panels.
        add(if (entry is Ingredient) row + mapOf(
            "hasNutrition" to entry.hasNutrition,
            "nutritionProfiles" to entry.nutritionProfiles.map { it.name },
        ) else row)
    }
    for (role in CulinaryFunction.entries) add(record("CulinaryFunction", role.name))
    for ((need, choices) in capabilities) {
        add(record("Capability", need.name) + ("equipment" to choices.equipmentNames()))
    }
    for (property in PhysicalProperty.entries) add(record("PhysicalProperty", property.name))
    for (change in Transformation.entries) add(record("Transformation", change.name))
    for (rule in rules) {
        add(record("TransformationRule", "${rule.property}:${rule.transformation}") + fields(rule))
    }
}

internal val groups = mapOf("Ingredient" to "ingredients", "Method" to "methods", "Equipment" to "equipment")
    .mapValues { (_, group) -> items.filter { it.group == group }.map { it.kind }.distinct() }

internal val byKind = records.groupBy { it.getValue("kind") as String }

internal fun kinds(catalog: String) = groups[catalog] ?: listOf(catalog).also {
    require(catalog in byKind) { "Unknown catalog '$catalog'. Use listCatalogs." }
}

// The Markdown ingredient table is shared by generated and hand-written recipes.
// Read it only for recipe queries and relationship checks.
private val recipeRows by lazy {
    byKind.getValue("Recipe").map { row ->
        val file = File(row.getValue("file") as String)
        val names = file.useLines { lines ->
            lines.map { it.trim() }
                .dropWhile { it != "## Ingredients" }
                .takeWhile { it == "## Ingredients" || !it.startsWith("## ") }
                .filter { it.startsWith("| [") }
                .map { resolve("ingredients", it.substringAfter('[').substringBefore(']')).entry.name }
                .distinct().toList()
        }
        require(names.isNotEmpty()) { "Missing ingredient references in $file" }
        row + ("ingredients" to names)
    }
}

internal fun rows(catalog: String) = kinds(catalog).flatMap {
    if (it == "Recipe") recipeRows else byKind.getValue(it)
}

internal data class Relation(val source: String, val field: String, val target: String)

internal val relations = listOf(
    Relation("Appliance", "functions", "Method"),
    Relation("Method", "alternative", "Capability"),
    Relation("Ingredient", "functions", "CulinaryFunction"),
    Relation("Ingredient", "properties", "PhysicalProperty"),
    Relation("Ingredient", "nutritionProfiles", "NutritionProfile"),
    Relation("Method", "benefits", "CulinaryFunction"),
    Relation("Method", "transformations", "Transformation"),
    Relation("Method", "required", "Capability"),
    Relation("Method", "equipment", "Equipment"),
    Relation("Capability", "equipment", "Equipment"),
    Relation("CulinaryPrinciple", "functions", "CulinaryFunction"),
    Relation("Recipe", "ingredients", "Ingredient"),
    Relation("Recipe", "perishables", "Ingredient"),
    Relation("TransformationRule", "property", "PhysicalProperty"),
    Relation("TransformationRule", "transformation", "Transformation"),
)

internal fun outgoing(catalog: String) = relations.filter { kinds(it.source).containsAll(kinds(catalog)) }

internal fun Record.valuesOf(field: String): List<*> = when (val value = get(field)) {
    is List<*> -> value
    else -> listOfNotNull(value)
}

internal fun checkRelationships() {
    for ((kind, entries) in byKind) {
        require(entries.distinctBy { it["name"] }.size == entries.size) { "Duplicate name in $kind" }
    }
    for (relation in relations) {
        val targets = rows(relation.target).groupBy { it["name"] }
        for (row in rows(relation.source)) {
            require(relation.field in row) { "Missing $relation on ${row["name"]}" }
            for (name in row.valuesOf(relation.field)) {
                require(targets[name]?.size == 1) { "Unresolved or ambiguous $relation: $name" }
            }
        }
    }
}
