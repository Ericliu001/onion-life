package com.onionloop.relationships

import com.onionloop.recipe.Item
import com.onionloop.recipe.resolve
import com.onionloop.relationships.Freezing.*
import com.onionloop.relationships.Keeps.*

// USE_FIRST suits the first two days, MIDWEEK about three to five, KEEPS_WELL a week or more.
internal enum class Keeps { USE_FIRST, MIDWEEK, KEEPS_WELL }
// COOKED_ONLY means blanch or cook first. NOT_NEEDED marks pantry goods.
internal enum class Freezing { WELL, COOKED_ONLY, POORLY, NOT_NEEDED }

/** Ordering and use-up guidance for meal plans. Pack labels and use-by dates take precedence. */
internal data class PlanningKnowledge(
    val item: Item,
    val keeps: Keeps,
    val keepsOpened: Keeps,
    val freezing: Freezing,
    val soldAs: String,
    val afterOpening: String,
    val freezingTip: String,
    val useUp: String,
    val cookedYield: String?,
)

// Ratings are cautious readings of these guides, for food stored as its storage field says.
// Where the guides differ, they lean towards the shorter time.
// https://www.nsw.gov.au/health-and-wellbeing/healthy-living/healthy-eating/making-food-last-longer
// https://hgic.clemson.edu/factsheet/food-storage-refrigerator-freezer/
// https://ohioline.osu.edu/factsheet/HYG-5403
// https://food.unl.edu/food-storage
// https://extension.oregonstate.edu/es/catalog/sp-50-766-foods-do-not-freeze-well
// https://extension.oregonstate.edu/ask-extension/featured/does-tofu-expire
// Reviewed 2027-01-01. Pack forms, use-up ideas and cooked yields are general kitchen guidance.
internal val planning = buildList {
    // keepsOpened applies once a pack is opened or the food is cut.
    fun addFoods(
        names: String, keeps: Keeps, keepsOpened: Keeps, freezing: Freezing,
        soldAs: String, afterOpening: String, freezingTip: String, useUp: String, cookedYield: String? = null,
    ) {
        for (name in names.split('|')) {
            add(PlanningKnowledge(resolve("ingredients", name), keeps, keepsOpened, freezing,
                soldAs, afterOpening, freezingTip, useUp, cookedYield))
        }
    }

    addFoods("Spinach", USE_FIRST, USE_FIRST, COOKED_ONLY,
        "Bag or bunch", "Keep dry with a paper towel and use next",
        "Wilt, squeeze dry and freeze in small portions",
        "Curry, soup, eggs or pasta")
    addFoods("Bok Choy", MIDWEEK, MIDWEEK, COOKED_ONLY,
        "Single or bunch", "Keep dry and use the loose leaves first",
        "Blanch and drain before freezing for soup",
        "Stir-fry, noodle soup or fried rice")
    addFoods("Lettuce", MIDWEEK, USE_FIRST, POORLY,
        "Whole head or bag", "Keep dry with a paper towel",
        "Turns limp and watery",
        "Salad, wraps or stirred into soup at the end")
    addFoods("Broccoli", MIDWEEK, MIDWEEK, COOKED_ONLY,
        "Whole head", "Refrigerate florets dry and use the stem too",
        "Blanch, cool and dry florets before freezing",
        "Stir-fry, pasta, soup or a traybake")
    addFoods("Cauliflower", KEEPS_WELL, MIDWEEK, COOKED_ONLY,
        "Whole or half head", "Wrap the cut side",
        "Blanch, cool and dry florets before freezing",
        "Curry, soup or a traybake")
    addFoods("Cabbage", KEEPS_WELL, KEEPS_WELL, COOKED_ONLY,
        "Whole, half or quarter head", "Wrap the cut side and trim it before the next use",
        "Blanch or cook first. Raw leaves turn limp",
        "Slaw, stir-fry, soup or fried rice")
    addFoods("Green Beans", MIDWEEK, MIDWEEK, COOKED_ONLY,
        "Loose or bag", "Keep dry",
        "Blanch, cool and dry before freezing",
        "Stir-fry, curry or a warm salad")
    addFoods("Celery", KEEPS_WELL, KEEPS_WELL, COOKED_ONLY,
        "Whole or half bunch", "Wrap the cut bunch",
        "Freeze chopped for soup. It loses all crunch",
        "Soup base, stew or stir-fry")
    addFoods("Carrot", KEEPS_WELL, MIDWEEK, COOKED_ONLY,
        "Loose or 1 kg bag", "Wrap cut pieces",
        "Blanch pieces before freezing",
        "Soup base, curry, slaw or roast vegetables")
    addFoods("Bell Pepper", KEEPS_WELL, MIDWEEK, WELL,
        "Loose or multipack", "Remove seeds and wrap the cut side",
        "Freeze sliced for cooked dishes",
        "Stir-fry, chilli, omelette or pasta sauce")
    addFoods("Cucumber", MIDWEEK, USE_FIRST, POORLY,
        "Single or small pack", "Wrap the cut end",
        "Turns limp and watery",
        "Salad, quick pickle or yoghurt dip")
    addFoods("Tomato", MIDWEEK, USE_FIRST, WELL,
        "Loose or punnet", "Refrigerate cut pieces covered",
        "Freeze chopped for sauce. Texture turns soft",
        "Pasta sauce, curry, eggs or soup")
    addFoods("Zucchini", MIDWEEK, MIDWEEK, COOKED_ONLY,
        "Loose", "Wrap the cut end",
        "Grate or slice and blanch before freezing",
        "Pasta, fritters, stir-fry or soup")
    addFoods("Eggplant", MIDWEEK, USE_FIRST, COOKED_ONLY,
        "Single", "Wrap the cut side, which will brown",
        "Cook before freezing",
        "Curry, traybake or pasta sauce")
    addFoods("Pumpkin", KEEPS_WELL, MIDWEEK, COOKED_ONLY,
        "Whole or cut piece", "Remove seeds, wrap and refrigerate",
        "Cook or blanch before freezing. Mash freezes well",
        "Soup, curry or roast vegetables")
    addFoods("Potato", KEEPS_WELL, USE_FIRST, COOKED_ONLY,
        "Loose or 2 kg bag", "Cover cut pieces with water, refrigerate and cook within a day",
        "Freeze as mash or in soup. Boiled pieces turn mealy",
        "Mash, soup, hash or curry")
    addFoods("Sweet Potato", KEEPS_WELL, MIDWEEK, COOKED_ONLY,
        "Loose", "Wrap and refrigerate cut pieces",
        "Cook before freezing. Mash freezes well",
        "Soup, curry, mash or roast vegetables")
    addFoods("Onion|Red Onion", KEEPS_WELL, MIDWEEK, WELL,
        "Loose or 1 kg bag", "Refrigerate cut pieces airtight",
        "Freeze chopped for cooked dishes",
        "Base for almost any sauce, soup or curry")
    addFoods("Garlic", KEEPS_WELL, MIDWEEK, WELL,
        "Whole bulb", "Refrigerate peeled cloves airtight for up to a week",
        "Freeze chopped in small portions for cooking",
        "Stir-fry, sauce, dressing or roast vegetables")
    addFoods("Ginger", KEEPS_WELL, KEEPS_WELL, WELL,
        "Piece by weight", "Wrap the cut end",
        "Freeze whole or sliced, then grate from frozen",
        "Stir-fry, curry, soup or tea")
    addFoods("Spring Onion", MIDWEEK, MIDWEEK, WELL,
        "Bunch", "Keep roots damp or wrap in a paper towel",
        "Freeze sliced for cooked dishes",
        "Eggs, fried rice, noodles or soup")
    addFoods("Canned Tomatoes", KEEPS_WELL, MIDWEEK, WELL,
        "400 g or 800 g tin", "Move to a covered container",
        "Freeze in a covered container",
        "Pasta sauce, curry, soup or chilli")
    addFoods("Frozen Peas|Frozen Corn|Frozen Mixed Vegetables", KEEPS_WELL, KEEPS_WELL, WELL,
        "Bag", "Reseal and return to the freezer at once",
        "Already frozen. Use from frozen",
        "Fried rice, soup, curry or pasta")
    addFoods("Apple", KEEPS_WELL, USE_FIRST, COOKED_ONLY,
        "Loose or bag", "Coat cut pieces in lemon juice",
        "Stew before freezing",
        "Porridge, slaw, salad or stewed fruit")
    addFoods("Avocado", MIDWEEK, USE_FIRST, WELL,
        "Single or small pack", "Press wrap onto the cut surface",
        "Mash with lemon or lime juice first",
        "Toast, salad, tacos or dip")
    addFoods("Banana", MIDWEEK, USE_FIRST, WELL,
        "Loose", "Use the same day",
        "Peel and slice first",
        "Smoothie, porridge, pancakes or banana bread")
    addFoods("Blueberry", USE_FIRST, USE_FIRST, WELL,
        "Punnet", "Keep dry and remove damaged berries",
        "Freeze in a single layer, then bag",
        "Porridge, yoghurt, smoothie or muffins")
    addFoods("Strawberry", USE_FIRST, USE_FIRST, WELL,
        "Punnet", "Keep dry and remove damaged berries",
        "Hull and freeze in a single layer, then bag",
        "Yoghurt, smoothie, porridge or sauce")
    addFoods("Lemon|Lime", KEEPS_WELL, MIDWEEK, WELL,
        "Loose or bag", "Wrap the cut side",
        "Freeze juice and zest in small portions",
        "Dressing, marinade, curry or drinks")
    addFoods("Orange", KEEPS_WELL, MIDWEEK, WELL,
        "Loose or bag", "Wrap the cut side",
        "Freeze juice, zest or peeled segments",
        "Salad, dressing, snack or smoothie")
    addFoods("Basil", USE_FIRST, USE_FIRST, WELL,
        "Bunch or small pack", "Stand stems in water",
        "Chop into oil and freeze in an ice cube tray for cooking",
        "Pasta, pesto, tomatoes or eggs")
    addFoods("Coriander", USE_FIRST, USE_FIRST, WELL,
        "Bunch", "Stand stems in water or wrap in a damp paper towel",
        "Chop and freeze in an ice cube tray for cooking",
        "Curry, salsa, noodle soup or dressing")
    addFoods("Mint", USE_FIRST, USE_FIRST, WELL,
        "Bunch or small pack", "Wrap in a damp paper towel",
        "Chop and freeze in an ice cube tray with water",
        "Yoghurt sauce, salad, peas or tea")
    addFoods("Parsley", MIDWEEK, MIDWEEK, WELL,
        "Bunch", "Wrap in a damp paper towel",
        "Chop and freeze in an ice cube tray for cooking",
        "Soup, pasta, eggs or grain salad")
    addFoods("Rosemary", MIDWEEK, MIDWEEK, WELL,
        "Small pack or bunch", "Wrap in a damp paper towel",
        "Freeze whole sprigs",
        "Roast vegetables, beans, stew or bread")
    addFoods("Button Mushroom|Portobello Mushroom", USE_FIRST, USE_FIRST, COOKED_ONLY,
        "Loose or punnet", "Keep in paper, not sealed plastic",
        "Cook until the liquid evaporates, then freeze",
        "Omelette, pasta, stir-fry or fried rice")
    addFoods("Chicken Breast|Chicken Thigh", USE_FIRST, USE_FIRST, WELL,
        "Tray by weight", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 3–6 months. Cook first if it was thawed from frozen",
        "Stir-fry, curry, soup or a traybake")
    addFoods("Ground Beef|Ground Pork", USE_FIRST, USE_FIRST, WELL,
        "Tray by weight", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 2–3 months. Cook first if it was thawed from frozen",
        "Pasta sauce, chilli, patties or stir-fry")
    addFoods("Sausage", USE_FIRST, USE_FIRST, WELL,
        "Tray or loose", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 1–2 months. Cook first if it was thawed from frozen",
        "Pasta sauce, bean stew or a traybake")
    addFoods("Beef Steak", MIDWEEK, MIDWEEK, WELL,
        "Tray by weight", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 6 months. Cook first if it was thawed from frozen",
        "Stir-fry, wraps or salad")
    addFoods("Pork Chop", MIDWEEK, MIDWEEK, WELL,
        "Tray by weight", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 4 months. Cook first if it was thawed from frozen",
        "Stir-fry, noodles or a traybake")
    addFoods("Bacon", KEEPS_WELL, MIDWEEK, WELL,
        "Sealed pack", "Reseal and use within a week, or sooner if the label says",
        "Separate slices with baking paper and use within 1 month",
        "Pasta, fried rice, soup or eggs")
    addFoods("Salmon|White Fish Fillet", USE_FIRST, USE_FIRST, WELL,
        "Fillet by weight or pack", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 3 months. Ask whether it was thawed from frozen. If so, cook before freezing",
        "Fish cakes, curry, pasta or rice bowl")
    addFoods("Shrimp", USE_FIRST, USE_FIRST, WELL,
        "By weight or frozen bag", "Cook the whole pack or freeze the rest in meal-size portions",
        "Use within 3 months. Ask whether it was thawed from frozen. If so, cook before freezing",
        "Stir-fry, fried rice, curry or pasta")
    addFoods("Canned Tuna", KEEPS_WELL, MIDWEEK, WELL,
        "Small or large tin", "Move to a covered container and use within 3 days",
        "Freeze drained for cooked dishes",
        "Pasta, rice bowl, fritters or sandwiches")
    addFoods("Chicken Egg", KEEPS_WELL, USE_FIRST, WELL,
        "Carton of 6 or 12", "Refrigerate cracked eggs covered and use soon",
        "Beat and freeze out of the shell. Never freeze in the shell",
        "Omelette, fried rice, fritters or baking")
    addFoods("Milk", KEEPS_WELL, MIDWEEK, WELL,
        "1, 2 or 3 L bottle", "Reseal and keep cold",
        "Leave room to expand. Shake after thawing and use in cooking",
        "Porridge, pancakes, white sauce or smoothie")
    addFoods("Cream", KEEPS_WELL, MIDWEEK, POORLY,
        "300 ml or 600 ml tub", "Cover and keep cold",
        "Separates. Use only in cooked sauces",
        "Pasta sauce, soup, scrambled eggs or mash")
    addFoods("Greek Yogurt", KEEPS_WELL, MIDWEEK, POORLY,
        "Single tub or 1 kg tub", "Cover and use a clean spoon",
        "Separates. Use thawed yoghurt in baking or smoothies",
        "Sauce, marinade, curry, breakfast or dip")
    addFoods("Butter", KEEPS_WELL, KEEPS_WELL, WELL,
        "250 g or 500 g block", "Wrap tightly",
        "Wrap tightly and freeze in usable pieces",
        "Sautéing, baking, toast or sauce")
    addFoods("Cheddar Cheese|Parmesan", KEEPS_WELL, KEEPS_WELL, WELL,
        "Block or grated bag", "Wrap tightly",
        "Grate first and use from frozen in cooked dishes",
        "Pasta, omelette, toast or soup")
    addFoods("Mozzarella", KEEPS_WELL, MIDWEEK, WELL,
        "Block, ball or grated bag", "Cover and keep fresh balls in their liquid",
        "Grate first and use from frozen in cooked dishes",
        "Pizza, pasta bake, toast or omelette")
    addFoods("Tofu", KEEPS_WELL, MIDWEEK, WELL,
        "Sealed block", "Cover with fresh water, refrigerate and use within 3 days",
        "Texture turns firmer and spongy. Thaw in the fridge",
        "Stir-fry, curry, fried rice or noodle soup")
    addFoods("Canned Chickpeas|Canned Black Beans|Canned Kidney Beans|Canned Lentils", KEEPS_WELL, MIDWEEK, WELL,
        "400 g tin", "Move to a covered container and use within 3 days",
        "Drain and freeze in a covered container",
        "Curry, chilli, soup, salad or mashed on toast")
    addFoods("Coconut Milk", KEEPS_WELL, MIDWEEK, WELL,
        "165 ml, 270 ml or 400 ml tin", "Move to a covered container and use within 3 days",
        "Separates but works in curry and soup",
        "Curry, soup, rice or porridge")
    addFoods("Chicken Stock|Vegetable Stock", KEEPS_WELL, MIDWEEK, WELL,
        "500 ml or 1 L carton, or powder", "Refrigerate and follow the label",
        "Freeze in an ice cube tray or measured portions",
        "Soup, risotto, stew or pan sauce")
    addFoods("Tomato Paste", KEEPS_WELL, MIDWEEK, WELL,
        "Tin, tub or sachets", "Move tinned paste to a covered container",
        "Freeze in tablespoon portions",
        "Chilli, curry, pasta sauce or stew")
    addFoods("White Rice|Jasmine Rice|Basmati Rice", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag", "Seal airtight",
        "Freeze cooked portions flat. Grains soften slightly",
        "Fried rice, rice bowl, soup or rice pudding",
        cookedYield = "About 2.5 times the dry weight. Weigh after cooking, as yield varies")
    addFoods("Brown Rice", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag", "Seal airtight",
        "Freeze cooked portions flat",
        "Fried rice, rice bowl, soup or salad",
        cookedYield = "About 2.5 times the dry weight. Weigh after cooking, as yield varies")
    addFoods("Pasta|Spaghetti", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "500 g pack", "Seal airtight",
        "Cooked pasta softens. Freeze it only in a saucy baked dish",
        "Soup, pasta bake or salad",
        cookedYield = "About 2 times the dry weight. Weigh after cooking, as yield varies")
    addFoods("Rice Noodles", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Pack", "Seal airtight",
        "Cooked noodles turn soft and break",
        "Stir-fry, soup or salad",
        cookedYield = "About 2.5 times the dry weight. Weigh after cooking, as yield varies")
    addFoods("Red Lentils", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag", "Seal airtight",
        "Freeze cooked as soup or curry",
        "Soup, curry or thickening a sauce",
        cookedYield = "About 2.5 times the dry weight. Weigh after cooking, as yield varies")
    addFoods("Rolled Oats", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag or box", "Seal airtight",
        "Freeze cooked porridge in portions",
        "Porridge, crumble, pancakes or meatballs")
    addFoods("Bread", MIDWEEK, MIDWEEK, WELL,
        "Loaf or rolls", "Keep sealed at room temperature",
        "Slice first and toast from frozen",
        "Toast, breadcrumbs, croutons or French toast")
    addFoods("Tortilla", KEEPS_WELL, MIDWEEK, WELL,
        "Pack", "Reseal and follow the label",
        "Separate with baking paper",
        "Wraps, quesadillas, chips or flat pizza")
    addFoods("All Purpose Flour|Self Rising Flour|Cornstarch|Baking Powder|Baking Soda", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag, box or tub", "Seal airtight",
        "Not needed",
        "Baking, batter or thickening where suitable")
    addFoods("Almonds|Peanuts|Sesame Seeds", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag", "Seal airtight",
        "Not needed for a short plan",
        "Salad, stir-fry, porridge or snack")
    addFoods("Peanut Butter", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Jar", "Reseal and use a clean spoon",
        "Not needed",
        "Satay sauce, toast, porridge or dressing")
    addFoods("Soy Sauce|Fish Sauce|Oyster Sauce|Mustard|Tomato Sauce", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bottle or jar", "Reseal and follow the label",
        "Not needed",
        "Marinade, stir-fry, dressing or sauce")
    addFoods("Mayonnaise", KEEPS_WELL, KEEPS_WELL, POORLY,
        "Jar or squeeze bottle", "Refrigerate and follow the label",
        "Separates",
        "Sandwiches, dressing, slaw or tuna")
    addFoods("Olive Oil|Canola Oil|Vegetable Oil|Sesame Oil", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bottle", "Reseal away from heat and light",
        "Not needed",
        "Cooking or dressing")
    addFoods("Rice Vinegar|White Vinegar|Apple Cider Vinegar", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bottle", "Reseal",
        "Not needed",
        "Dressing or quick pickles for spare vegetables")
    addFoods("Sugar|Brown Sugar|Salt", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Bag or tub", "Seal airtight",
        "Not needed",
        "Seasoning, baking or pickling")
    addFoods("Black Pepper|Chili Flakes|Curry Powder|Ground Cinnamon|Ground Cumin|Ground Turmeric|Paprika|Garlic Powder", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Jar or sachet", "Seal airtight away from light",
        "Not needed",
        "Season roast vegetables, soup, eggs or rice as suits")
    addFoods("Water", KEEPS_WELL, KEEPS_WELL, NOT_NEEDED,
        "Tap or bottle", "Keep covered",
        "Not needed",
        "Cooking or drinking")
}
