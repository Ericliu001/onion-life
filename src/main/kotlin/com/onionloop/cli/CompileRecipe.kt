package com.onionloop.cli

import com.onionloop.recipe.*
import com.onionloop.relationships.Kitchen
import java.io.File

private val sections = mapOf("Cookware" to "Cookware", "KitchenTool" to "Kitchen Tools",
    "Appliance" to "Appliances", "Consumable" to "Consumables")

internal fun compileRecipe(plan: Plan, kitchen: Kitchen = Kitchen(emptyList(), false)): String = with(plan) {
    val conflicts = applianceConflicts()
    require(conflicts.isEmpty()) { conflicts.joinToString(". ") }
    val totals = shoppingList()
    val resources = steps.flatMap { it.resources }.distinct()
    val markdown = buildString {
        fun references(heading: String, items: List<Item>) {
            if (items.isEmpty()) return
            appendLine("\n$heading")
            items.forEach { appendLine("- ${it.ref}") }
        }
        fun field(title: String, text: String) = appendLine("\n#### $title\n$text")

        appendLine("# $name")
        description?.let { appendLine("\n$it") }
        appendLine("\n## Overview\n")
        appendLine("- Servings — $servings")
        appendLine("- Preparation — ${steps.filterNot { it.cooking }.sumOf { it.minutes }} minutes")
        appendLine("- Cooking — ${steps.filter { it.cooking }.sumOf { it.minutes }} minutes")
        appendLine("- Total — ${steps.maxOf { it.end }} minutes")
        appendLine("\n## Ingredients\n")
        appendLine("| Ingredient | Quantity |")
        appendLine("|---|---|")
        for ((item, total) in totals) {
            appendLine("| ${item.ref} | ${decimal(total.value)} ${total.unit} |")
        }
        references("## Equipment", resources.filterNot { it.kind == "Consumable" })
        references("## Consumables", resources.filter { it.kind == "Consumable" })
        appendLine("\n## Nutrition\n")
        append(nutrition(totals))
        appendLine("\n## Steps")
        for ((index, step) in steps.withIndex()) {
            appendLine("\n### Step ${index + 1} — ${step.title}")
            if (step.inputs.isNotEmpty()) {
                appendLine("\n#### Inputs")
                for (n in step.inputs) appendLine("- [Step $n: ${steps[n - 1].output}] — all")
            }
            if (step.ingredients.isNotEmpty()) {
                appendLine("\n#### Ingredients")
                step.ingredients.forEach { (item, qty) -> appendLine("- ${item.ref} — $qty") }
            }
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
            field("Output", step.output)
        }
    }
    checkRecipe(markdown, kitchen)
    markdown
}

internal fun compileFile(file: File, out: File?, kitchen: Kitchen): String {
    val markdown = compileRecipe(parsePlan(readYaml(file)), kitchen)
    if (out == null) return markdown
    require(out.extension == "md" && file.canonicalFile != out.canonicalFile) { "Choose a separate .md output" }
    out.parentFile?.mkdirs()
    out.writeText(markdown)
    return "Recipe OK: $out"
}
