package com.onionloop.cli

import com.onionloop.catalog.Registry
import com.onionloop.query.*
import com.onionloop.recipe.resolve
import com.onionloop.relationships.describeTransformation
import com.onionloop.relationships.Kitchen
import com.onionloop.relationships.checkKnowledge
import com.onionloop.schema.*
import java.io.File
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    try {
        val options = args.drop(1).associate { it.substringBefore('=') to it.substringAfter('=') }
        println(command(args.first(), options))
    } catch (e: IllegalArgumentException) {
        System.err.println(e.message)
        exitProcess(1)
    }
}

private fun kitchen(options: Map<String, String>): Kitchen {
    val equipment = options["equipment"]?.takeIf { it.isNotBlank() }?.split(',').orEmpty()
    val strict = options["strictEquipment"]?.let {
        requireNotNull(it.toBooleanStrictOrNull()) { "strictEquipment must be true or false" }
    } ?: false
    return Kitchen(equipment.map { resolve("equipment", it) }, strict)
}

internal fun command(task: String, options: Map<String, String> = emptyMap()): String {
    val catalogs = Registry.catalogs
    val result = when {
        task == "listWorkflows" -> listWorkflows(options["query"].orEmpty())
        task == "showWorkflow" -> showWorkflow(options.required("name"))
        task == "describeTransformation" -> describeTransformation(options.required("ingredient"), options.required("method"))
        task == "renderRecipe" -> return compileFile(File(options.required("file")), options["out"]?.let(::File),
            kitchen(options), options.required("view"))
        task == "compileRecipe" -> return compileFile(File(options.required("file")), options["out"]?.let(::File), kitchen(options))
        task == "checkRecipe" -> {
            val file = File(options.required("file"))
            require(file.isFile && file.canRead()) { "Cannot read $file" }
            checkRecipe(file.readText(), kitchen(options))
            return "Recipe OK: $file"
        }
        task == "checkCatalogs" -> {
            val commands = Registry::class.java.getResourceAsStream("/catalogs.txt")!!.bufferedReader().readLines()
            require(commands == catalogs.map { "${it.kind} ${it.plural}" }) { "Registry and catalogs.txt differ" }
            return "${catalogs.size} catalogs, ${catalogs.sumOf { it.all.size }} entries OK"
        }
        task == "checkKnowledge" -> {
            checkRelationships()
            checkKnowledge()
        }
        task == "getInventory" -> byKind.mapValues { (_, entries) -> entries.map { it["name"] } }
        task == "listCatalogs" -> (byKind.keys + groups.keys).associateWith { kind ->
            Registry.byKind[kind]?.let { "list${it.plural}  show$kind" } ?: "query -Pcatalog=$kind"
        }
        task == "describeCatalog" -> describe(options.required("catalog"))
        task == "listRelationships" -> relations.map { mapOf("source" to it.source, "field" to it.field, "target" to it.target) }
        task.startsWith("list") -> Registry.byPlural.getValue(task.removePrefix("list")).all.map { it.name }
        task.startsWith("show") || task == "query" || task == "related" -> query(task, options)
        else -> throw IllegalArgumentException("Unknown task $task")
    }
    return when (options["format"] ?: "text") {
        "json" -> json(result)
        "text" -> when {
            task.startsWith("list") && result is List<*> && task != "listRelationships" -> result.joinToString("\n")
            task.startsWith("show") && result is Map<*, *> && result.size == 1 -> render(result.values.single())
            else -> render(result)
        }
        else -> throw IllegalArgumentException("Use -Pformat=text or json")
    }
}
