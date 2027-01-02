package com.onionloop.relationships

import com.onionloop.recipe.Item

/** Named appliances are exhaustive. Strict mode also restricts tools, cookware and consumables. */
internal class Kitchen(val available: List<Item>, val strict: Boolean) {
    private val appliances = available.filter { it.kind == "Appliance" }
    val constrained = strict || appliances.isNotEmpty()

    fun allows(item: Item) = item in available || !strict && (item.kind != "Appliance" || appliances.isEmpty())

    fun issues(step: Int, techniques: List<Item>, resources: List<Item>) = buildList {
        for (item in resources.filterNot(::allows)) add("Step $step requires unavailable ${item.ref}")
        for (method in methods.filter { it.item in techniques }) {
            if (!constrained && method.item.kind != "CookingMethod") continue
            for (need in method.missing(resources)) {
                val choices = listOfNotNull(need, method.alternative)
                    .flatMap { capabilities.getValue(it) }.joinToString(" or ") { it.entry.name }
                add("Step $step needs $choices for ${method.name}")
            }
        }
    }
}
