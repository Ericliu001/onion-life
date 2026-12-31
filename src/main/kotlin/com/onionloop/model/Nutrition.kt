package com.onionloop.model

data class Nutrition(
    override val name: String,
    val foodState: String,
    val referenceWeightGrams: Double,
    val energyKcal: Double?,
    val proteinGrams: Double?,
    val carbohydrateGrams: Double?,
    val sugarGrams: Double?,
    val fatGrams: Double?,
    val saturatedFatGrams: Double?,
    val fibreGrams: Double?,
    val sodiumMg: Double?,
    val vitamins: Map<String, Double>,
    val minerals: Map<String, Double>,
    val source: String,
) : Prompt {
    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "foodState" to foodState,
        "referenceWeightGrams" to referenceWeightGrams.toString(),
        "energyKcal" to (energyKcal?.toString() ?: "unknown"),
        "proteinGrams" to (proteinGrams?.toString() ?: "unknown"),
        "carbohydrateGrams" to (carbohydrateGrams?.toString() ?: "unknown"),
        "sugarGrams" to (sugarGrams?.toString() ?: "unknown"),
        "fatGrams" to (fatGrams?.toString() ?: "unknown"),
        "saturatedFatGrams" to (saturatedFatGrams?.toString() ?: "unknown"),
        "fibreGrams" to (fibreGrams?.toString() ?: "unknown"),
        "sodiumMg" to (sodiumMg?.toString() ?: "unknown"),
        "vitamins" to vitamins.toSortedMap().entries.joinToString { (unit, amount) -> "$unit=$amount" }.ifEmpty { "unknown" },
        "minerals" to minerals.toSortedMap().entries.joinToString { (unit, amount) -> "$unit=$amount" }.ifEmpty { "unknown" },
        "source" to source,
    )
}
