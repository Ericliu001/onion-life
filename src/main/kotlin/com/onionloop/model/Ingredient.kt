package com.onionloop.model

data class Ingredient(
    override val name: String,
    val aliases: List<String>,
    val category: String,
    val nutritionProfiles: List<Nutrition>,
    val nutritionUnavailableReason: String? = null,
    val storageType: StorageType,
    val processing: Set<ProcessingType>,
    val cookingState: CookingState,
    val preparationRequirements: Set<PreparationRequirement>,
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
    val purchaseOptions: List<PurchaseOption> = emptyList(),
) : Prompt {
    val hasNutrition: Boolean get() = nutritionProfiles.isNotEmpty()

    init {
        require(if (hasNutrition) nutritionUnavailableReason == null else !nutritionUnavailableReason.isNullOrBlank()) {
            "$name needs either nutrition profiles or a reason for missing data"
        }
        require(nutritionProfiles.distinctBy { it.state.lowercase() }.size == nutritionProfiles.size) {
            "Duplicate nutrition state for $name"
        }
    }

    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "aliases" to aliases.joinToString("; "),
        "category" to category,
        "nutritionProfiles" to nutritionProfiles.joinToString { it.name }.ifEmpty { "unavailable" },
        "nutritionUnavailableReason" to (nutritionUnavailableReason ?: "not applicable"),
        "hasNutrition" to hasNutrition.toString(),
        "storageType" to storageType.name,
        "processing" to processing.joinToString(),
        "cookingState" to cookingState.name,
        "preparationRequirements" to preparationRequirements.joinToString(),
        "description" to description,
        "flavour" to flavour,
        "aroma" to aroma,
        "texture" to texture,
        "edibleParts" to edibleParts,
        "preparation" to preparation,
        "cookingBehaviour" to cookingBehaviour,
        "typicalQuantity" to typicalQuantity,
        "purchaseOptions" to purchaseOptions.joinToString().ifEmpty { "unknown" },
        "selection" to selection,
        "storage" to storage,
        "precautions" to precautions,
        "notes" to notes,
    )
}
