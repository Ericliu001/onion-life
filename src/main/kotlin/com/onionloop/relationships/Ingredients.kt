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

internal enum class PhysicalProperty { RELEASES_WATER, DENSE, STARCHY, HEAT_SETTING, VOLATILE_AROMATICS, HIGH_SUGAR, LEAFY, MELTABLE, ABSORBENT, BREADED, PRECOOKED_STARCH }

// Typical purchased state only. Unlisted foods have no inferred properties.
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
    register("Frozen Broccoli|Frozen Green Beans|Frozen Brussels Sprouts|Frozen Cauliflower|Frozen Chopped Onion|Frozen Snow Peas|Frozen Peas and Carrots|Frozen Bell Pepper|Frozen Zucchini|Frozen Asparagus|Frozen Stir Fry Vegetables|Frozen Cauliflower Rice|Frozen Corn on the Cob", PhysicalProperty.RELEASES_WATER)
    register("Frozen Butternut Squash|Frozen Sweet Potato", PhysicalProperty.DENSE)
    register("Frozen Spinach|Frozen Collard Greens", PhysicalProperty.LEAFY, PhysicalProperty.RELEASES_WATER)
    register("Frozen Edamame|Frozen Lima Beans", PhysicalProperty.DENSE)
    register("Frozen Blackberries|Frozen Blueberries|Frozen Sour Cherries|Frozen Strawberries|Frozen Raspberries|Frozen Mixed Berries|Frozen Mango|Frozen Pineapple|Frozen Banana", PhysicalProperty.RELEASES_WATER)
    register("Frozen French Fries|Frozen Hash Browns|Frozen Potato Puffs|Frozen Potato Wedges|Frozen Sweet Potato Fries|Frozen Roast Potatoes", PhysicalProperty.STARCHY)
    register("Frozen Onion Rings", PhysicalProperty.BREADED)
    register("Frozen Chicken Nuggets|Frozen Chicken Tenders|Frozen Chicken Patties|Frozen Fish Sticks|Frozen Breaded Fish|Frozen Breaded Shrimp", PhysicalProperty.BREADED)
    register("Frozen Raw Shrimp|Frozen Cod Fillet|Frozen Salmon Fillet|Frozen Seafood Mix|Frozen Squid Rings", PhysicalProperty.RELEASES_WATER)
    register("Frozen Chicken Breast|Frozen Chicken Wings|Frozen Beef Patties", PhysicalProperty.RELEASES_WATER)
    register("Frozen Pork Dumplings|Frozen Pork and Chive Dumplings|Frozen Chicken Dumplings|Frozen Vegetable Dumplings|Frozen Wontons|Frozen Bao Buns|Frozen Pierogi", PhysicalProperty.STARCHY)
    register("Frozen Spring Rolls|Frozen Samosas|Frozen Egg Rolls", PhysicalProperty.STARCHY)
    register("Frozen Puff Pastry|Frozen Shortcrust Pastry", PhysicalProperty.STARCHY)
    register("Frozen Waffles|Frozen Garlic Bread", PhysicalProperty.STARCHY)
    register("Microwave White Rice|Microwave Jasmine Rice|Microwave Brown Rice|Microwave Basmati Rice|Microwave Quinoa|Microwave Mixed Grains", PhysicalProperty.PRECOOKED_STARCH)
    register("Frozen Udon Noodles", PhysicalProperty.PRECOOKED_STARCH)
    register("Fresh Egg Noodles|Fresh Udon Noodles|Fresh Ravioli|Fresh Tortellini|Potato Gnocchi", PhysicalProperty.STARCHY)
    register("Instant Noodles|Instant Mashed Potatoes|Instant Oats", PhysicalProperty.STARCHY)
    register("Beetroot|Baby Carrots|Radish|Red Cabbage|Napa Cabbage|Celeriac|Fennel Bulb|Romaine Lettuce|Iceberg Lettuce|Snow Peas|Jalapeno|Pickling Cucumber", PhysicalProperty.RELEASES_WATER)
    register("Kale|Swiss Chard|Collard Greens|Arugula|Watercress|Mustard Greens|Endive|Salad Mix|Shredded Cabbage|Coleslaw Mix", PhysicalProperty.LEAFY)
    register("Asparagus|Brussels Sprouts|Leek|Parsnip|Butternut Squash|Turnip|Taro|Yam|Sweet Corn|Rutabaga|Okra", PhysicalProperty.DENSE)
    register("Mung Bean Sprouts|Baby Corn|Chinese Broccoli", PhysicalProperty.RELEASES_WATER)
    register("Shallot|Red Chili|Peeled Garlic", PhysicalProperty.VOLATILE_AROMATICS)
    register("Shiitake Mushroom|Oyster Mushroom|Enoki Mushroom|Cremini Mushroom|Shimeji Mushroom", PhysicalProperty.RELEASES_WATER)
    register("Grapes|Pear|Mango|Pineapple|Watermelon|Kiwi|Peach|Plum|Apricot|Nectarine|Sweet Cherries|Raspberries|Blackberries|Grapefruit|Mandarin|Cantaloupe|Honeydew Melon|Papaya|Pomegranate|Fresh Fig|Guava|Passion Fruit|Cranberries|Asian Pear", PhysicalProperty.RELEASES_WATER)
    register("Raisins|Dates|Dried Apricots|Prunes|Dried Figs|Dried Cranberries", PhysicalProperty.HIGH_SUGAR)
    register("Ground Chicken|Ground Turkey|Ground Lamb", PhysicalProperty.RELEASES_WATER)
    register("Rainbow Trout|Blue Mussels|Scallops|Squid|Cod Fillet|Tilapia", PhysicalProperty.RELEASES_WATER)
    register("Baked Beans|Canned Pinto Beans|Canned Cannellini Beans|Refried Beans", PhysicalProperty.STARCHY)
    register("Canned Corn|Canned Beets|Canned Green Beans", PhysicalProperty.RELEASES_WATER)
    register("Gouda|Swiss Cheese|Brie|Colby Cheese", PhysicalProperty.MELTABLE)
    register("Bagel|Pita Bread|Naan|Rye Bread|Whole Wheat Bread|Sourdough Bread|English Muffin|Burger Bun|Baguette|Flatbread", PhysicalProperty.STARCHY)
    register("Breadcrumbs|Panko", PhysicalProperty.ABSORBENT)
    register("Quinoa|Pearl Barley|Couscous|Bulgur|Millet|Buckwheat|Sushi Rice|Wild Rice|Whole Wheat Pasta|Rice Vermicelli|Soba Noodles|Egg Noodles", PhysicalProperty.STARCHY)
    register("Dill|Chives|Fresh Oregano", PhysicalProperty.VOLATILE_AROMATICS)
    register("Dried Thyme|Dried Oregano|Bay Leaf|Ground Coriander|Five Spice Powder|Ground Cloves|Ground Nutmeg|Ground Ginger|Smoked Paprika|Onion Powder", PhysicalProperty.VOLATILE_AROMATICS)
    register("Honey|Maple Syrup", PhysicalProperty.HIGH_SUGAR)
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
    addFoods("Frozen Broccoli|Frozen Green Beans|Frozen Brussels Sprouts|Frozen Cauliflower|Frozen Chopped Onion|Frozen Snow Peas|Frozen Peas and Carrots|Frozen Bell Pepper|Frozen Zucchini|Frozen Asparagus|Frozen Stir Fry Vegetables|Frozen Cauliflower Rice|Frozen Corn on the Cob", 0, FIBRE, COLOUR,
        tip = "Spread over a wide pan so steam can escape.")
    addFoods("Frozen Butternut Squash|Frozen Sweet Potato", 0, FIBRE, BODY,
        tip = "Use in a thick soup or roast in a single layer.")
    addFoods("Frozen Spinach|Frozen Collard Greens", 0, FIBRE, COLOUR,
        tip = "Drain excess liquid after cooking before adding to fillings.")
    addFoods("Frozen Edamame|Frozen Lima Beans", 0, PROTEIN, FIBRE,
        tip = "Cook as directed and scatter over a grain bowl.")
    addFoods("Frozen Blackberries|Frozen Blueberries|Frozen Sour Cherries|Frozen Strawberries|Frozen Raspberries|Frozen Mixed Berries|Frozen Mango|Frozen Pineapple|Frozen Banana", 0, SWEETNESS, ACIDITY,
        tip = "Use the released juice in a fruit sauce or oat topping.")
    addFoods("Frozen French Fries|Frozen Hash Browns|Frozen Potato Puffs|Frozen Potato Wedges|Frozen Sweet Potato Fries|Frozen Roast Potatoes", 0, CARBOHYDRATE, CRUNCH,
        tip = "Leave gaps between pieces for a crisp finish.")
    addFoods("Frozen Onion Rings", 0, CRUNCH, CARBOHYDRATE,
        tip = "Serve dips separately to keep the coating crisp.")
    addFoods("Frozen Chicken Nuggets|Frozen Chicken Tenders|Frozen Chicken Patties|Frozen Fish Sticks|Frozen Breaded Fish|Frozen Breaded Shrimp", 0, PROTEIN, CRUNCH,
        tip = "Space pieces apart and check the package for cooking instructions.")
    addFoods("Frozen Raw Shrimp|Frozen Cod Fillet|Frozen Salmon Fillet|Frozen Seafood Mix|Frozen Squid Rings", 0, PROTEIN, TENDERNESS,
        tip = "Check thawing directions and drain excess moisture before browning.")
    addFoods("Frozen Cooked Shrimp", 0, PROTEIN, TENDERNESS,
        tip = "Follow the package directions and avoid prolonged reheating.")
    addFoods("Frozen Chicken Breast|Frozen Chicken Wings|Frozen Beef Patties", 0, PROTEIN, UMAMI,
        tip = "Check package thawing directions before portioning for cooking.")
    addFoods("Frozen Meatballs|Frozen Falafel", 0, PROTEIN, UMAMI,
        tip = "Use the cooking method specified on the pack before adding to a sauce.")
    addFoods("Frozen Pork Dumplings|Frozen Pork and Chive Dumplings|Frozen Chicken Dumplings|Frozen Vegetable Dumplings|Frozen Wontons|Frozen Bao Buns|Frozen Pierogi", 0, CARBOHYDRATE, CHEWINESS,
        tip = "Check the filling and use the package method before adding sauce or broth.")
    addFoods("Frozen Spring Rolls|Frozen Samosas|Frozen Egg Rolls", 0, CRUNCH, CARBOHYDRATE,
        tip = "Keep pieces separate and serve with a dipping sauce.")
    addFoods("Frozen Lasagna|Frozen Cheese Lasagna|Frozen Spaghetti Bolognese|Frozen Fried Rice|Frozen Chicken Curry|Frozen Macaroni and Cheese|Frozen Pizza|Frozen Cheese Pizza|Frozen Pepperoni Pizza|Frozen Burrito", 0, CARBOHYDRATE, UMAMI,
        tip = "Check the sauce and seasoning before adding garnishes.")
    addFoods("Frozen Puff Pastry|Frozen Shortcrust Pastry", 0, FAT, CARBOHYDRATE,
        tip = "Keep dough cold while shaping and bake as directed.")
    addFoods("Frozen Waffles|Frozen Garlic Bread", 0, CARBOHYDRATE, CRUNCH,
        tip = "Heat according to the pack just before serving.")
    addFoods("Microwave White Rice|Microwave Jasmine Rice|Microwave Brown Rice|Microwave Basmati Rice|Microwave Quinoa|Microwave Mixed Grains", 0, CARBOHYDRATE,
        tip = "Loosen the grains after heating and portion by actual pouch or cup weight.")
    addFoods("Frozen Udon Noodles", 0, CARBOHYDRATE, CHEWINESS,
        tip = "Separate strands gently after heating.")
    addFoods("Fresh Egg Noodles|Fresh Udon Noodles|Fresh Ravioli|Fresh Tortellini|Potato Gnocchi", 1, CARBOHYDRATE, CHEWINESS,
        tip = "Separate strands as they soften and check seasoning before adding sauce.")
    addFoods("Instant Noodles|Instant Mashed Potatoes|Instant Oats", 0, CARBOHYDRATE, BODY,
        tip = "Check whether boiling or soaking is required and add seasoning gradually.")
    addFoods("Prepared Tomato Soup|Prepared Pumpkin Soup|Prepared Mushroom Soup|Prepared Chicken Noodle Soup|Prepared Vegetable Soup|Prepared Lentil Soup|Prepared Minestrone", 0, MOISTURE, BODY,
        tip = "Use as a quick soup base and taste before adding salt.")
    addFoods("Instant Miso Soup|Instant Chicken Soup|Instant Tomato Soup", 0, UMAMI, MOISTURE,
        tip = "Measure dilution water according to the label.")
    addFoods("Beetroot|Baby Carrots|Radish|Red Cabbage|Napa Cabbage|Celeriac|Fennel Bulb|Romaine Lettuce|Iceberg Lettuce|Snow Peas|Jalapeno|Pickling Cucumber", 2, FRESHNESS, CRUNCH,
        tip = "Slice thinly and dress just before serving.")
    addFoods("Kale|Swiss Chard|Collard Greens|Arugula|Watercress|Mustard Greens|Endive|Salad Mix|Shredded Cabbage|Coleslaw Mix", 2, FIBRE, COLOUR,
        tip = "Separate thick stems from leaves for more even cooking.")
    addFoods("Asparagus|Brussels Sprouts|Leek|Parsnip|Butternut Squash|Turnip|Taro|Yam|Sweet Corn|Rutabaga|Okra", 2, FIBRE, BODY,
        tip = "Cut into similar sized pieces before roasting or simmering.")
    addFoods("Mung Bean Sprouts|Baby Corn|Chinese Broccoli", 2, FIBRE, CRUNCH,
        tip = "Cook in a wide pan and drain extra liquid before seasoning.")
    addFoods("Shallot|Red Chili|Peeled Garlic", 2, AROMATIC_DEPTH, PUNGENCY,
        tip = "Chop finely and add to a dressing or cook gently in oil.")
    addFoods("Shiitake Mushroom|Oyster Mushroom|Enoki Mushroom|Cremini Mushroom|Shimeji Mushroom", 2, UMAMI, CHEWINESS,
        tip = "Cook thoroughly in small batches so moisture can evaporate.")
    addFoods("Grapes|Pear|Mango|Pineapple|Watermelon|Kiwi|Peach|Plum|Apricot|Nectarine|Sweet Cherries|Raspberries|Blackberries|Grapefruit|Mandarin|Cantaloupe|Honeydew Melon|Papaya|Pomegranate|Fresh Fig|Guava|Passion Fruit|Cranberries|Asian Pear", 2, SWEETNESS, FRESHNESS,
        tip = "Use ripe pieces in fruit salads or spoon over yogurt.")
    addFoods("Raisins|Dates|Dried Apricots|Prunes|Dried Figs|Dried Cranberries", 0, SWEETNESS, CHEWINESS,
        tip = "Chop into oats or soften in warm liquid for a sauce.")
    addFoods("Ground Chicken|Ground Turkey|Ground Lamb", 2, PROTEIN, UMAMI,
        tip = "Brown in batches and break into small crumbles for a filling.")
    addFoods("Chicken Wings|Chicken Drumsticks|Pork Belly|Pork Tenderloin|Beef Strips|Lamb Chops", 2, PROTEIN, RICHNESS,
        tip = "Allow room around each piece for even browning.")
    addFoods("Rotisserie Chicken|Cooked Chicken Breast|Sliced Ham|Sliced Turkey Breast", 1, PROTEIN, SALTINESS,
        tip = "Slice across the grain for sandwiches or add near the end of cooking.")
    addFoods("Rainbow Trout|Blue Mussels|Scallops|Squid|Cod Fillet|Tilapia", 2, PROTEIN, UMAMI,
        tip = "Drain excess surface liquid for better browning.")
    addFoods("Canned Sardines|Canned Salmon|Canned Crab", 1, PROTEIN, UMAMI,
        tip = "Check for bones and use flaked fish in rice bowls or toast.")
    addFoods("Baked Beans|Canned Pinto Beans|Canned Cannellini Beans|Refried Beans", 1, PROTEIN, FIBRE,
        tip = "For a thicker sauce mash a spoonful of beans.")
    addFoods("Silken Tofu|Tempeh", 1, PROTEIN, BODY,
        tip = "Simmer gently in a seasoned broth.")
    addFoods("Canned Corn|Canned Beets|Canned Green Beans", 1, FIBRE, SWEETNESS,
        tip = "Drain before adding to a salad or skillet.")
    addFoods("Cottage Cheese|Ricotta|Plain Yogurt", 0, PROTEIN, CREAMINESS,
        tip = "Spoon over toast or fold into a filling.")
    addFoods("Cream Cheese|Sour Cream", 0, RICHNESS, CREAMINESS,
        tip = "Stir in off heat for a smoother sauce.")
    addFoods("Feta Cheese|Blue Cheese|Goat Cheese", 0, SALTINESS, UMAMI,
        tip = "Crumble over salads or grain bowls before serving.")
    addFoods("Gouda|Swiss Cheese|Brie|Colby Cheese", 0, FAT, RICHNESS,
        tip = "Grate or slice thinly for even melting.")
    addFoods("Soy Milk|Oat Milk|Almond Milk", 0, MOISTURE, BODY,
        tip = "Check for added sugar before using in a savoury dish.")
    addFoods("Bagel|Pita Bread|Naan|Rye Bread|Whole Wheat Bread|Sourdough Bread|English Muffin|Burger Bun|Baguette|Flatbread", 1, CARBOHYDRATE, CHEWINESS,
        tip = "Split or slice and toast lightly for sandwiches.")
    addFoods("Breadcrumbs|Panko", 0, CARBOHYDRATE, CRUNCH,
        tip = "Sprinkle on top of a bake or use for breading.")
    addFoods("Quinoa|Pearl Barley|Couscous|Bulgur|Millet|Buckwheat|Sushi Rice|Wild Rice|Whole Wheat Pasta|Rice Vermicelli|Soba Noodles|Egg Noodles", 1, CARBOHYDRATE, FIBRE,
        tip = "Measure dry before cooking and allow for expansion.")
    addFoods("Hoisin Sauce|Teriyaki Sauce|Gochujang|Miso Paste|Pesto|Tomato Pasta Sauce|Canned Tomato Sauce|Tomato Passata|Curry Paste|Curry Sauce|Salsa|Sriracha|Chili Crisp|Barbecue Sauce|Worcestershire Sauce|Tahini", 0, UMAMI, BODY,
        tip = "Taste before adding salt and thin with a little cooking liquid.")
    addFoods("Hummus|Guacamole|Tzatziki", 0, BODY, CREAMINESS,
        tip = "Spread on a wrap or serve alongside crunchy vegetables.")
    addFoods("Dill|Chives|Fresh Oregano", 2, FRESHNESS, FRAGRANCE,
        tip = "Chop and scatter over the finished dish.")
    addFoods("Dried Thyme|Dried Oregano|Bay Leaf|Ground Coriander|Five Spice Powder|Ground Cloves|Ground Nutmeg|Ground Ginger|Smoked Paprika|Onion Powder", 0, AROMATIC_DEPTH, FRAGRANCE,
        tip = "Add in small amounts and adjust after tasting.")
    addFoods("Cashews|Walnuts|Pecans|Pistachios|Pumpkin Seeds|Sunflower Seeds|Chia Seeds|Flaxseed", 0, CRUNCH, FAT,
        tip = "Scatter over salads or toast gently for extra aroma.")
    addFoods("Honey|Maple Syrup", 0, SWEETNESS,
        tip = "Stir into dressings or brush on late in cooking.")
}
