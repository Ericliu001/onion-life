package com.onionloop.knowledge

import com.onionloop.recipe.Item

/** Named appliances are exhaustive. Tools can be suggestions unless the inventory is complete. */
internal class Kitchen(val available: List<Item>, val strict: Boolean) {
    private val appliances = available.filter { it.kind == "Appliance" }
    val constrained = strict || appliances.isNotEmpty()

    fun allows(item: Item) = item in available || !strict && (item.kind != "Appliance" || appliances.isEmpty())

    fun supports(method: MethodKnowledge): Boolean {
        val missing = method.missing(available)
        if (strict) return missing.isEmpty()
        if (appliances.isNotEmpty()) return missing.none { need ->
            capabilities.getValue(need).all { it.kind == "Appliance" }
        }
        // A partial tool query such as "Frying Pan" should still show the other requirements.
        return available.isEmpty() || method.required.isEmpty() ||
            method.required.any { it !in missing }
    }

    fun issues(step: Int, techniques: List<Item>, resources: List<Item>) = buildList {
        for (item in resources.filterNot(::allows)) add("Step $step requires unavailable ${item.ref}")
        for (method in methods.filter { it.item in techniques }) {
            if (!constrained && method.item.kind != "CookingMethod") continue
            for (need in method.missing(resources)) {
                val choices = capabilities.getValue(need).joinToString(" or ") { it.entry.name }
                add("Step $step needs $choices for ${method.name}")
            }
        }
    }
}
