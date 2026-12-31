package com.onionloop.model

data class Ingredient(
    override val name: String,
    val aliases: List<String>,
    val category: String,
    val description: String,
    val flavour: String,
    val aroma: String,
    val texture: String,
    val edibleParts: String,
    val preparation: String,
    val cookingBehaviour: String,
    val typicalQuantity: String,
    val selection: String,
    val storage: String,
    val precautions: String,
    val notes: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "aliases" to aliases.joinToString("; "),
        "category" to category,
        "description" to description,
        "flavour" to flavour,
        "aroma" to aroma,
        "texture" to texture,
        "edibleParts" to edibleParts,
        "preparation" to preparation,
        "cookingBehaviour" to cookingBehaviour,
        "typicalQuantity" to typicalQuantity,
        "selection" to selection,
        "storage" to storage,
        "precautions" to precautions,
        "notes" to notes,
    )
}
