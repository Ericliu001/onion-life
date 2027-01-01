package com.onionloop.relationships

import com.onionloop.recipe.resolve
import com.onionloop.relationships.PhysicalProperty.*
import com.onionloop.relationships.Transformation.*

internal data class TransformationRule(
    val property: PhysicalProperty,
    val transformation: Transformation,
    val outcome: String,
    val opportunity: String,
    val risk: String,
)

internal val rules = listOf(
    TransformationRule(BREADED, CRISPING, "Dry, crisp coating",
        "Allow air circulation and add wet sauces after cooking.", "A browned crust does not establish doneness."),
    TransformationRule(PRECOOKED_STARCH, REHEATING, "Softened grains or strands",
        "Separate clumps after heating as directed.", "Excess heating dries the edges."),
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
    TransformationRule(RELEASES_WATER, SOFTENING, "Soft pieces in their own juices",
        "Keep the juices for a sauce or let them evaporate for a drier result.", "Excess liquid can dilute seasoning."),
    TransformationRule(LEAFY, SOFTENING, "Wilted leaves",
        "Add near the end and stop when the leaves collapse.", "Prolonged cooking can dull the colour."),
    TransformationRule(MELTABLE, HEATING, "Melted cheese",
        "Use gentle heat and stop once melted.", "Prolonged heat can separate the fat."),
    TransformationRule(ABSORBENT, BROWNING, "Golden surface",
        "Brush lightly with oil for even coverage.", "Excess oil can make pieces greasy."),
    TransformationRule(STARCHY, REHEATING, "Softer centre",
        "Cover loosely to retain steam.", "Uncovered edges can dry out."),
)

internal fun describeTransformation(ingredient: String, method: String): Map<String, Any> {
    val food = resolve("ingredients", ingredient)
    val technique = resolve("methods", method)
    val properties = ingredients.single { it.item == food }.properties
    val changes = methods.single { it.item == technique }.transformations
    val matches = rules.filter { it.property in properties && it.transformation in changes }
    return mapOf(
        "ingredient" to food.entry.name, "method" to technique.entry.name,
        "properties" to properties, "transformations" to changes,
        "rules" to matches.map { rule -> mapOf(
            "property" to rule.property, "transformation" to rule.transformation,
            "outcome" to rule.outcome, "opportunity" to rule.opportunity, "risk" to rule.risk
        ) }
    )
}
