package com.onionloop.model

enum class NutritionBasis { FOOD_COMPOSITION_DATABASE, REPRESENTATIVE_PRODUCT_AVERAGE, ESTIMATED, PACKAGE_LABEL }

data class Nutrition(
    override val name: String,
    val foodState: String,
    val state: String,
    val referenceWeightGrams: Double?,
    val referenceVolumeMl: Double? = null,
    val basis: NutritionBasis = NutritionBasis.FOOD_COMPOSITION_DATABASE,
    val cholesterolMg: Double? = null,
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
    val energyKj = energyKcal?.times(4.184)

    init {
        require((referenceWeightGrams == null) != (referenceVolumeMl == null))
        require((referenceWeightGrams ?: referenceVolumeMl!!).let { it.isFinite() && it > 0 })
        require(state.isNotBlank() && source.isNotBlank())
        val values = listOfNotNull(energyKcal, energyKj, proteinGrams, carbohydrateGrams, sugarGrams,
            fatGrams, saturatedFatGrams, fibreGrams, sodiumMg, cholesterolMg) + vitamins.values + minerals.values
        require(values.isNotEmpty() && values.all { it.isFinite() && it >= 0 }) { "Invalid nutrients in $name" }
    }

    override fun fields(): Map<String, String> = linkedMapOf(
        "name" to name,
        "foodState" to foodState,
        "state" to state,
        "basis" to basis.name,
        "energyKj" to (energyKj?.toString() ?: "unknown"),
        "cholesterolMg" to (cholesterolMg?.toString() ?: "unknown"),
        "referenceVolumeMl" to (referenceVolumeMl?.toString() ?: "unknown"),
        "referenceWeightGrams" to (referenceWeightGrams?.toString() ?: "unknown"),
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
