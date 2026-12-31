package com.onionloop.recipe

import com.onionloop.catalog.Registry
import com.onionloop.model.*

internal data class Item(val kind: String, val entry: Prompt) {
    val ref get() = "[$kind: ${entry.name}]"
    val group get() = when (entry) {
        is Ingredient -> "ingredients"
        is Appliance, is Cookware, is KitchenTool, is Consumable -> "equipment"
        is Technique -> "methods"
        is FoodSafetyRule -> "safety"
        is CulinaryPrinciple -> "principles"
        else -> null
    }
}

internal val items = Registry.catalogs.flatMap { catalog -> catalog.all.map { Item(catalog.kind, it) } }

internal fun resolve(group: String, query: String): Item {
    val name = query.substringAfter(':').trim()
    val candidates = items.filter { it.group == group &&
        (':' !in query || it.kind.equals(query.substringBefore(':').trim(), true)) }
    val matches = candidates.filter { it.entry.name.equals(name, true) }.ifEmpty {
        candidates.filter { (it.entry as? Ingredient)?.aliases.orEmpty().any { alias -> alias.equals(name, true) } }
    }
    require(matches.isNotEmpty()) { "Unknown $group entry '$query'. Use getInventory." }
    require(matches.size == 1) { "Ambiguous '$query'. Qualify with Kind: Name from ${matches.map { it.ref }}" }
    return matches.single()
}
