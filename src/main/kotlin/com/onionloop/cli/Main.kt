package com.onionloop.cli

import com.onionloop.catalog.Registry
import com.onionloop.knowledge.Settings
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

internal fun command(task: String, options: Map<String, String> = emptyMap()): String {
    fun required(key: String) = requireNotNull(options[key]?.takeIf { it.isNotBlank() }) { "$task requires -P$key" }
    val catalogs = Registry.catalogs
    return when {
        task in planningCommands -> cookingCommand(task, options)
        task == "getInventory" -> inventory(options)
        task == "getRecipeContext" -> recipeContext(options)
        task == "compileRecipe" -> compileFile(File(required("file")), options["out"]?.let(::File), Settings(options).kitchen)
        task == "listCatalogs" -> catalogs.joinToString("\n") { "${it.kind}  list${it.plural}  show${it.kind}" }
        task == "checkCatalogs" -> {
            val commands = Registry::class.java.getResourceAsStream("/catalogs.txt")!!.bufferedReader().readLines()
            require(commands == catalogs.map { "${it.kind} ${it.plural}" }) { "Registry and catalogs.txt differ" }
            "${catalogs.size} catalogs, ${catalogs.sumOf { it.all.size }} entries OK"
        }
        task == "checkRecipe" -> {
            val file = File(required("file"))
            require(file.isFile && file.canRead()) { "Cannot read $file" }
            checkRecipe(file.readText(), Settings(options).kitchen)
            "Recipe OK: $file"
        }
        task.startsWith("list") -> Registry.byPlural.getValue(task.removePrefix("list")).all.joinToString("\n") { it.name }
        task.startsWith("show") -> {
            val entry = Registry.byKind.getValue(task.removePrefix("show"))[required("name")]
            require("field" !in options || "fields" !in options) { "Choose either -Pfield or -Pfields" }
            val keys = when {
                "field" in options -> listOf(required("field"))
                "fields" in options -> required("fields").split(',').map(String::trim)
                else -> return entry.toPrompt()
            }
            val fields = entry.fields()
            keys.joinToString("\n") { key ->
                val value = requireNotNull(fields[key]) { "Unknown field '$key'. Available: ${fields.keys.joinToString()}" }
                if (keys.size == 1) value else "$key: $value"
            }
        }
        else -> throw IllegalArgumentException("Unknown task $task")
    }
}
