package com.onionloop.cli

import com.onionloop.recipe.*
import com.onionloop.relationships.Kitchen
import java.io.File

private val sections = mapOf("Cookware" to "Cookware", "KitchenTool" to "Kitchen Tools",
    "Appliance" to "Appliances", "Consumable" to "Consumables")

private fun StringBuilder.references(heading: String, items: List<Item>) {
    if (items.isEmpty()) return
    appendLine("\n$heading")
    items.forEach { appendLine("- ${it.ref}") }
}

private fun StringBuilder.field(title: String, text: String) = appendLine("\n#### $title\n$text")

private fun shopping(totals: Map<Item, Total>) = buildString {
    appendLine("\n## Ingredients\n")
    appendLine("| Ingredient | Quantity |")
    appendLine("|---|---|")
    for ((item, total) in totals) {
        appendLine("| ${item.ref} | ${decimal(total.value)} ${total.unit} |")
    }
}

private fun Plan.equipment() = buildString {
    val resources = steps.flatMap { it.resources }.distinct()
    references("## Equipment", resources.filterNot { it.kind == "Consumable" })
    references("## Consumables", resources.filter { it.kind == "Consumable" })
}

private fun Plan.instructions(preparationOnly: Boolean = false) = buildString {
    val selected = steps.withIndex().filter { (_, step) ->
        !preparationOnly || step.methods.any { it.kind == "PreparationMethod" || it.kind == "ProcessingMethod" }
    }
    if (selected.isEmpty()) {
        appendLine("No preparation or processing methods listed.")
        return@buildString
    }
    appendLine(if (preparationOnly) "## Preparation" else "\n## Steps")
    for ((index, step) in selected) {
        appendLine("\n### Step ${index + 1} — ${step.title}")
        if (step.inputs.isNotEmpty()) {
            appendLine("\n#### Inputs")
            for (n in step.inputs) appendLine("- [Step $n: ${steps[n - 1].output}] — all")
        }
        val states = step.inputs.mapNotNull { n ->
            val input = steps[n - 1]
            input.outputState?.let { "- ${input.output} — ${it.describe()}" }
        }
        if (states.isNotEmpty()) field("Input States", states.joinToString("\n"))
        if (step.ingredients.isNotEmpty()) {
            appendLine("\n#### Ingredients")
            step.ingredients.forEach { (item, qty) -> appendLine("- ${item.ref} — $qty") }
        }
        val uses = step.ingredients.mapNotNull { use ->
            val details = listOfNotNull(
                use.roles.takeIf { it.isNotEmpty() }?.joinToString { it.name.lowercase().replace('_', ' ') },
                use.preparation.takeIf { it.isNotEmpty() }?.joinToString { it.entry.name },
                use.desiredOutcome
            )
            if (details.isEmpty()) null else "- ${use.item.entry.name} — ${details.joinToString(" · ")}"
        }
        if (uses.isNotEmpty()) field("Ingredient Uses", uses.joinToString("\n"))
        for ((kind, title) in sections) {
            references("#### $title", step.resources.filter { it.kind == kind })
        }
        references("#### Techniques", step.methods)
        references("#### Culinary Principles", step.principles)
        references("#### Safety Rules", step.rules)
        step.heat?.let { field("Heat", it) }
        val duration = if (step.minutes == 1) "1 minute" else "${step.minutes} minutes"
        field("Duration", "$duration (start at minute ${step.start})")
        field("Instructions", step.instructions.mapIndexed { i, text -> "${i + 1}. $text" }.joinToString("\n"))
        field("Completion Indicators", step.done)
        step.outputState?.let { field("Output State", it.describe()) }
        field("Output", step.output)
    }
}

private fun Plan.timeline() = buildString {
    appendLine("## Timeline")
    for ((index, step) in steps.withIndex().sortedBy { it.value.start }) {
        val dependencies = step.inputs.joinToString { "step $it" }
        append("- Minutes ${step.start}–${step.end} — step ${index + 1}, ${step.title}")
        if (dependencies.isNotEmpty()) append(" (after $dependencies)")
        step.activeMinutes?.let { append(" · $it minutes hands-on") }
        appendLine()
    }
}

private fun Plan.imagePrompt() = buildString {
    val final = steps.last()
    appendLine("Photograph one plated serving of $name.")
    appendLine(final.outputState?.appearance ?: "${final.output} — ${final.done}")
    final.outputState?.texture?.takeIf { it.isNotEmpty() }?.let { appendLine("Show ${it.joinToString()} textures.") }
    append("Use natural side lighting and keep the food in focus. Omit text and labels.")
}

internal fun compileRecipe(plan: Plan, kitchen: Kitchen = Kitchen(emptyList(), false), view: String = "full"): String = with(plan) {
    val conflicts = applianceConflicts()
    require(conflicts.isEmpty()) { conflicts.joinToString(". ") }
    val totals = shoppingList()
    val shopping = shopping(totals)
    val equipment = equipment()
    val nutrition = "\n## Nutrition\n\n" + nutrition(totals)
    val instructions = instructions()
    val markdown = buildString {
        appendLine("# $name")
        description?.let { appendLine("\n$it") }
        appendLine("\n## Overview\n")
        appendLine("- Servings — $servings")
        appendLine("- Preparation — ${steps.filterNot { it.cooking }.sumOf { it.minutes }} minutes")
        appendLine("- Cooking — ${steps.filter { it.cooking }.sumOf { it.minutes }} minutes")
        appendLine("- Total — ${steps.maxOf { it.end }} minutes")
        append(shopping)
        append(equipment)
        append(nutrition)
        append(instructions)
    }
    checkRecipe(markdown, kitchen)
    val content = when (view) {
        "full" -> return markdown
        "shopping" -> shopping
        "equipment" -> equipment
        "nutrition" -> nutrition
        "cooking" -> instructions
        "preparation" -> instructions(preparationOnly = true)
        "timeline" -> timeline()
        "image" -> return imagePrompt()
        else -> throw IllegalArgumentException("Use full, shopping, equipment, nutrition, cooking, preparation, timeline or image")
    }
    "# $name — $servings serving${if (servings == 1) "" else "s"}\n\n${content.trim()}\n"
}

internal fun compileFile(file: File, out: File?, kitchen: Kitchen, view: String = "full"): String {
    val markdown = compileRecipe(parsePlan(readJson(file)), kitchen, view)
    if (out == null) return markdown
    require(out.extension == "md" && file.canonicalFile != out.canonicalFile) { "Choose a separate .md output" }
    out.parentFile?.mkdirs()
    out.writeText(markdown)
    return "Recipe OK: $out"
}
