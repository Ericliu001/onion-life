package com.onionloop.relationships

import com.onionloop.relationships.CulinaryFunction.*
import com.onionloop.recipe.*

internal enum class CulinaryFunction {
    SWEETNESS, SALTINESS, ACIDITY, BITTERNESS, UMAMI, RICHNESS, PUNGENCY, FRESHNESS,
    AROMATIC_DEPTH, FRAGRANCE, TOASTED_AROMA, FERMENTED_AROMA, CRUNCH, CREAMINESS, TENDERNESS, CHEWINESS,
    MOISTURE, LUBRICATION, BODY, BINDING, THICKENING, EMULSIFYING, COATING, PROTEIN,
    CARBOHYDRATE, FIBRE, FAT, COLOUR, CONTRAST, LIFT
}

// Functions are potential contributions, not nutrient amounts or a taste prediction.
// Prep is a rough hands-on estimate for one serving, excluding cooking.
internal data class IngredientKnowledge(
    val item: Item,
    val prepMinutes: Int,
    val functions: Set<CulinaryFunction>,
    val tip: String?,
) {
    val properties get() = physicalProperties[item].orEmpty()


}

internal enum class PhysicalProperty { RELEASES_WATER, DENSE, STARCHY, HEAT_SETTING, VOLATILE_AROMATICS, HIGH_SUGAR, LEAFY, MELTABLE, ABSORBENT }

// Typical raw state only. Unlisted foods have no inferred properties.
private val physicalProperties = buildMap {
    fun register(names: String, vararg properties: PhysicalProperty) {
        for (name in names.split('|')) put(resolve("ingredients", name), properties.toSet())
    }
    register("Button Mushroom|Portobello Mushroom|Tofu|Zucchini|Tomato", PhysicalProperty.RELEASES_WATER)
    register("Potato|Sweet Potato", PhysicalProperty.DENSE, PhysicalProperty.STARCHY)
    register("Carrot|Pumpkin|Broccoli|Cauliflower", PhysicalProperty.DENSE)
    register("Mint|Basil|Coriander|Parsley|Spring Onion|Sesame Oil", PhysicalProperty.VOLATILE_AROMATICS)
    register("Spinach", PhysicalProperty.LEAFY, PhysicalProperty.RELEASES_WATER)
    register("Cheddar Cheese|Mozzarella", PhysicalProperty.MELTABLE)
    register("Bread|Eggplant", PhysicalProperty.ABSORBENT)
    register("Sugar|Brown Sugar", PhysicalProperty.HIGH_SUGAR)
    register("Chicken Egg", PhysicalProperty.HEAT_SETTING)
}

internal val ingredients = buildList {
    fun addFoods(names: String, prep: Int, vararg roles: CulinaryFunction, tip: String? = null) {
        for (name in names.split('|')) {
            add(IngredientKnowledge(resolve("ingredients", name), prep, roles.toSet(), tip))
        }
    }

    addFoods("Spring Onion", 1, FRESHNESS, CRUNCH, FRAGRANCE, COLOUR, PUNGENCY,
        tip = "Cook the whites first and scatter the greens over the finished dish.")
    addFoods("Mint|Basil|Coriander|Parsley", 1, FRESHNESS, FRAGRANCE, COLOUR,
        tip = "Tear tender leaves over the dish just before serving.")
    addFoods("Rosemary", 1, FRAGRANCE, AROMATIC_DEPTH)
    addFoods("Garlic|Ginger", 1, AROMATIC_DEPTH, PUNGENCY, FRAGRANCE,
        tip = "Crush for a quick infusion or grate for even distribution.")
    addFoods("Onion|Red Onion", 2, PUNGENCY, SWEETNESS, AROMATIC_DEPTH, CRUNCH,
        tip = "Keep raw for bite or cook gently for sweetness.")
    addFoods("Cucumber|Celery|Lettuce", 1, FRESHNESS, CRUNCH, MOISTURE,
        tip = "Slice directly into the serving bowl and dress at the last moment.")
    addFoods("Cabbage|Bok Choy", 2, CRUNCH, FIBRE, FRESHNESS,
        tip = "Slice stems thinly and add tender leaves last.")
    addFoods("Carrot|Bell Pepper", 2, SWEETNESS, COLOUR, CRUNCH, FIBRE)
    addFoods("Spinach", 1, COLOUR, FIBRE, TENDERNESS, MOISTURE)
    addFoods("Tomato", 1, ACIDITY, UMAMI, SWEETNESS, MOISTURE, COLOUR,
        tip = "Crush some pieces for sauce and leave others intact.")
    addFoods("Canned Tomatoes", 0, ACIDITY, UMAMI, BODY, MOISTURE)
    addFoods("Tomato Paste", 0, UMAMI, BODY, COLOUR, ACIDITY)
    addFoods("Potato|Sweet Potato|Pumpkin", 3, BODY, CARBOHYDRATE, FIBRE)
    addFoods("Zucchini|Eggplant", 2, MOISTURE, TENDERNESS, BODY)
    addFoods("Cauliflower|Broccoli|Green Beans", 3, CRUNCH, FIBRE, BODY)
    addFoods("Frozen Mixed Vegetables|Frozen Corn|Frozen Peas", 0, SWEETNESS, COLOUR, FIBRE,
        tip = "Allow for cooking from frozen according to the packet.")
    addFoods("Button Mushroom|Portobello Mushroom", 2, UMAMI, CHEWINESS, MOISTURE,
        tip = "For browning, leave room for evaporation and add sauce last.")
    addFoods("Lemon|Lime", 1, ACIDITY, FRESHNESS, FRAGRANCE,
        tip = "Use zest for aroma and juice for acidity.")
    addFoods("Apple", 1, CRUNCH, FRESHNESS, SWEETNESS, ACIDITY,
        tip = "Choose a tart variety for acidity and leave the skin on for crunch.")
    addFoods("Orange|Strawberry|Blueberry", 1, SWEETNESS, ACIDITY, FRESHNESS, COLOUR)
    addFoods("Banana", 1, SWEETNESS, BODY, CREAMINESS)
    addFoods("Avocado", 1, CREAMINESS, RICHNESS, FAT, FIBRE)
    addFoods("Chicken Egg", 1, PROTEIN, RICHNESS, BINDING, TENDERNESS, EMULSIFYING,
        tip = "Beat before cooking for binding or scramble separately for distinct curds.")
    addFoods("Canned Tuna", 1, PROTEIN, UMAMI, BODY, tip = "Drain before folding through.")
    addFoods("Salmon|Chicken Thigh|Ground Pork|Ground Beef", 2, PROTEIN, UMAMI, RICHNESS)
    addFoods("Shrimp|White Fish Fillet|Pork Chop|Beef Steak|Chicken Breast", 3, PROTEIN, UMAMI)
    addFoods("Bacon|Sausage", 1, SALTINESS, RICHNESS, UMAMI, PROTEIN)
    addFoods("Tofu", 1, PROTEIN, BODY, TENDERNESS)
    addFoods("Canned Chickpeas|Canned Lentils|Canned Black Beans|Canned Kidney Beans", 1,
        PROTEIN, FIBRE, BODY, THICKENING, tip = "Mash a spoonful to thicken the dish without a blender.")
    addFoods("Red Lentils", 1, FIBRE, PROTEIN, THICKENING)
    addFoods("White Rice|Brown Rice|Jasmine Rice|Basmati Rice", 1, CARBOHYDRATE, BODY,
        tip = "Count cooking time unless rice is already cooked.")
    addFoods("Pasta|Rice Noodles|Spaghetti", 0, CARBOHYDRATE, CHEWINESS)
    addFoods("Bread|Tortilla", 0, CARBOHYDRATE, BODY, CRUNCH, tip = "Toast for crunch.")
    addFoods("Rolled Oats", 0, CARBOHYDRATE, FIBRE, THICKENING)
    addFoods("All Purpose Flour|Self Rising Flour|Cornstarch", 0, THICKENING, COATING, BINDING)
    addFoods("Baking Soda|Baking Powder", 0, LIFT)
    addFoods("Sesame Seeds|Peanuts|Almonds", 0, CRUNCH, TOASTED_AROMA, FAT,
        tip = "For toasted aroma, use roasted nuts.")
    addFoods("Peanut Butter", 0, RICHNESS, BODY, THICKENING, TOASTED_AROMA, PROTEIN)
    addFoods("Greek Yogurt", 0, ACIDITY, CREAMINESS, PROTEIN, BODY)
    addFoods("Milk|Cream|Coconut Milk", 0, CREAMINESS, MOISTURE, BODY)
    addFoods("Butter", 0, RICHNESS, FAT, LUBRICATION, FRAGRANCE)
    addFoods("Cheddar Cheese|Parmesan", 1, UMAMI, RICHNESS, SALTINESS, PROTEIN)
    addFoods("Mozzarella", 1, RICHNESS, CHEWINESS, PROTEIN)
    addFoods("Mayonnaise", 0, COATING, CREAMINESS, RICHNESS, ACIDITY)
    addFoods("Mustard", 0, PUNGENCY, ACIDITY, EMULSIFYING)
    addFoods("Soy Sauce", 0, UMAMI, SALTINESS, FERMENTED_AROMA,
        tip = "Taste after reducing before adding more soy sauce, as evaporation concentrates the salt.")
    addFoods("Oyster Sauce", 0, UMAMI, SALTINESS, SWEETNESS, BODY, COATING,
        tip = "Stir in a little water to help the sauce spread evenly, then reduce to a glaze.")
    addFoods("Fish Sauce", 0, UMAMI, SALTINESS, FERMENTED_AROMA, PUNGENCY,
        tip = "Add gradually. Cook longer for a milder aroma or add near the end for a more pungent finish.")
    addFoods("Tomato Sauce", 0, ACIDITY, SWEETNESS, COLOUR)
    addFoods("Vegetable Stock|Chicken Stock", 0, MOISTURE, UMAMI)
    addFoods("Water", 0, MOISTURE)
    addFoods("Salt", 0, SALTINESS)
    addFoods("Sugar|Brown Sugar", 0, SWEETNESS)
    addFoods("Rice Vinegar|White Vinegar|Apple Cider Vinegar", 0, ACIDITY)
    addFoods("Vegetable Oil|Canola Oil|Olive Oil", 0, FAT, LUBRICATION, RICHNESS)
    addFoods("Sesame Oil", 0, RICHNESS, FRAGRANCE, FAT, TOASTED_AROMA,
        tip = "Choose toasted sesame oil for a fragrant finish.")
    addFoods("Garlic Powder|Ground Cinnamon|Ground Cumin|Curry Powder", 0, AROMATIC_DEPTH, FRAGRANCE)
    addFoods("Ground Turmeric|Paprika", 0, COLOUR, AROMATIC_DEPTH)
    addFoods("Black Pepper|Chili Flakes", 0, PUNGENCY, AROMATIC_DEPTH)
}
