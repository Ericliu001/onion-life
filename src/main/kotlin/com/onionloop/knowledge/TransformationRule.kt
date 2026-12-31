package com.onionloop.knowledge

import com.onionloop.knowledge.PhysicalProperty.*
import com.onionloop.knowledge.Transformation.*

internal data class TransformationRule(
    val property: PhysicalProperty,
    val transformation: Transformation,
    val outcome: String,
    val opportunity: String,
    val risk: String,
)

private val rules = listOf(
    TransformationRule(RELEASES_WATER, BROWNING, "Surface browning after evaporation",
        "Leave room for evaporation and season with liquids late.", "Crowding traps moisture."),
    TransformationRule(RELEASES_WATER, CRISPING, "Dry, crisp edges",
        "Dry the surface and add wet sauce after crisping.", "Wet coatings soften the crust."),
    TransformationRule(STARCHY, CRISPING, "Crisp exterior",
        "Dry the cut surfaces and spread pieces out.", "Overlapping pieces can stay soft."),
    TransformationRule(DENSE, SOFTENING, "Evenly tender centre",
        "Use small even pieces and check the thickest centre.", "Large pieces soften more slowly."),
    TransformationRule(DENSE, BROWNING, "Browned edges",
        "Cut thick parts smaller for even cooking.", "The outside can brown before the centre softens."),
    TransformationRule(HEAT_SETTING, SETTING, "Tender set curds",
        "Fold gently over moderate heat until fully set.", "Excess heat can toughen the curds."),
    TransformationRule(VOLATILE_AROMATICS, HEATING, "Mellower aroma",
        "Reserve a fresh portion for finishing when suitable.", "Prolonged heat can disperse delicate aromas."),
    TransformationRule(HIGH_SUGAR, BROWNING, "Rapid surface colouring",
        "Apply sugary coatings near the end.", "Sugar can scorch before the centre cooks."),
)

// HEATING also applies to specific heat transformations such as crisping and softening.
internal fun IngredientKnowledge.rulesFor(method: MethodKnowledge) = rules.filter {
    it.property in properties && (it.transformation in method.transformations ||
        it.transformation == HEATING && method.item.kind == "CookingMethod")
}
