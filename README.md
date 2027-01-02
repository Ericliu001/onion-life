# Onion Life

Onion Life exposes cooking catalogs and their relationships, validates recipes and compiles
JSON into Markdown. The calling agent knows the user, chooses what to query and applies
personal preferences and constraints. Onion Life stores no user profile.

## Start here

Use JDK 17 and the Gradle wrapper from the repository root.

## Discover workflows

```sh
./gradlew -q listWorkflows
./gradlew -q listWorkflows -Pquery=flavour -Pformat=json
./gradlew -q showWorkflow -Pname=RequestToDish
./gradlew -q showWorkflow -Pname=DishToRecipe
./gradlew -q showWorkflow -Pname=IngredientToMeals
./gradlew -q showWorkflow -Pname=RequestToMealPlan
```

Search matches names and summaries case-insensitively. Use the exact listed
name to retrieve Markdown. Both tasks accept `-Pformat=json` and return a
name-to-summary object or a Markdown string respectively.

- [RequestToDish](workflows/recipe/request-to-dish.md) helps design a dish.
  The calling agent asks questions as meaningful choices arise. Collaboration
  is the default. Infer autonomous or guided mode from the user's request.
- [DishToRecipe](workflows/recipe/dish-to-recipe.md) takes a concept or a
  direct request and produces a validated recipe. Start here for a known dish.
  See the [example plan](recipes/tomato-egg-rice/recipe.json).
- [IngredientToMeals](workflows/recipe/ingredient-to-meals.md) starts from food
  on special or already at home and helps the agent plan meals and one shop.
- [RequestToMealPlan](workflows/recipe/request-to-meal-plan.md) guides the agent in planning
  several days of meals, by batch cooking or a different dish each day, without wasting food.

## Catalog commands

```sh
./gradlew -q listCatalogs
./gradlew -q describeCatalog -Pcatalog=Ingredient
./gradlew -q listRelationships
./gradlew -q query -Pcatalog=Ingredient -Pnames='Egg|Rice' -Pfields=name,functions
./gradlew -q related -Pcatalog=Appliance -Pname="Food Processor" -Prelation=functions -Pfields=name,description
./gradlew -q related -Pcatalog=Method -Pname="Air Frying" -Prelation=required -Pfields=name,equipment
./gradlew -q compileRecipe -Pfile=recipes/tomato-egg-rice/recipe.json
```

Use `Ingredient`, `Method` and `Equipment` to query across catalog types. Filter with
`-Pwhere='functions=CRUNCH'` or combine conditions with `;`. Add `-Pformat=json` to
catalog queries for structured output. For each required capability, choose one of its
equipment options. The agent determines which items are available.

For a single `compileRecipe` or `checkRecipe` invocation, optionally supply
`-Pequipment="Microwave,Air Fryer"` to limit appliances. With `-PstrictEquipment=true`,
list every available tool, vessel, appliance and consumable. These checks apply only to
that invocation. The recipe’s `profiles` field maps ingredients to food nutrition records.

## Find food by retail form

A food describes a generic purchase. Storage refers to the unopened form.
Use aliases such as `Chicken Mince`, `Ground Chicken`, `Frozen Chips` or
`Frozen French Fries`. For the legacy sweet condiment use `Ketchup` (Tomato Sauce).
For cooking use `Canned Tomato Sauce` or `Tomato Pasta Sauce`.

```sh
./gradlew -q query -Pcatalog=Ingredient -Pwhere='storageType=FROZEN' -Pfields=name,processing,cookingState,preparationRequirements
./gradlew -q query -Pcatalog=Ingredient -Pwhere='preparationRequirements=READY_TO_EAT;functions=PROTEIN' -Pfields=name,functions,nutritionProfiles
./gradlew -q related -Pcatalog=Ingredient -Pname='White Rice' -Prelation=nutritionProfiles -Pfields=name,state,foodState,basis,energyKcal,source
./gradlew -q query -Pcatalog=Ingredient -Pwhere='hasNutrition=false' -Pfields=name,nutritionUnavailableReason
```

A frozen product can be raw, partly cooked or ready to reheat. Check the actual
label for allergens, thawing, appliance compatibility and cooking instructions.
Preparation minutes exclude cooking. An empty transformation result indicates a gap.

Use `oz` and `lb` for mass, `us-cup`, `us-tbsp`, `us-tsp` and `us-fl-oz` for US
customary volume. Existing `cup` and `tbsp` still mean 250 ml and 20 ml.
For package quantities use measured amounts. See [recipe nutrition](workflows/recipe/dish-to-recipe.md#nutrition-inputs).

## Compare purchase options

```sh
./gradlew -q query -Pcatalog=Ingredient -Pnames='Potato|Chicken Breast|Chicken Egg' -Pmarket=AU -Pfields=name,purchaseOptions,soldAs -Pformat=json
```

Each ingredient owns its `purchaseOptions`. Use a two-letter country code to
filter the options. Omit `-Pmarket` to see all markets. An empty list means
coverage is missing. Use `soldAs` for general guidance in that case.

For whole packs, `quantity` and `unit` describe one pack. Count a tray marked
“approx. 1 kg” as exactly 1 kg for planning. Only loose goods have
`variableQuantity=true`, so 1 kg loose allows a 600 g purchase.
Use `drainedQuantity` in the same unit for drained recipes when supplied.
See [pack sizes and sources](docs/purchase-options.md).

## Find recipes by ingredient

Use canonical names from the Ingredient catalogue. The `ingredients` relation
includes every item in each registered recipe’s Markdown ingredient table,
including pantry staples. Combine filters to require both items.

```sh
./gradlew -q query -Pcatalog=Recipe -Pwhere='ingredients=Soy Sauce' -Pfields=name,ingredients,file
./gradlew -q query -Pcatalog=Recipe -Pwhere='ingredients=Tofu;ingredients=Soy Sauce' -Pfields=name,totalMinutes
./gradlew -q related -Pcatalog=Recipe -Pname='Chinese tomato and egg rice' -Prelation=ingredients -Pfields=name,functions
```

## Plan several days

The calling agent makes the plan. These catalogs supply the facts for it.

```sh
./gradlew -q query -Pcatalog=Ingredient -Pwhere='keeps=USE_FIRST' -Pfields=name,useUp
./gradlew -q query -Pcatalog=Recipe -Pwhere='leftovers=FREEZES' -Pfields=name,file,portions
./gradlew -q query -Pcatalog=FoodSafetyRule -Pwhere='category=Leftovers' -Pfields=name,requirements
```

| Field | Values |
|---|---|
| Ingredient `keeps`, `keepsOpened` | `USE_FIRST` (two days), `MIDWEEK` (three to five), `KEEPS_WELL` (a week or more) |
| Ingredient `freezing` | `WELL`, `COOKED_ONLY` (blanch or cook first), `POORLY`, `NOT_NEEDED` (pantry goods) |
| Recipe `leftovers` | `EAT_FRESH`, `FRIDGE`, `FREEZES` |
| Recipe `planningRole` | `COMPLETE_MEAL`, `BASE`, `SIDE`, `PANTRY_MEAL` |

Ingredients also have `soldAs`, `afterOpening`, `freezingTip`, `useUp` and, for dry
staples, `cookedYield`. Ratings are guides for ordering meals. Pack labels and use-by
dates take precedence. Recipe `perishables` lists the fresh, chilled and tinned
ingredients to use once opened. Follow [RequestToMealPlan](workflows/recipe/request-to-meal-plan.md)
to combine them.

## Compose a dish

Use ingredient functions to choose roles for this dish. Query a method against
an ingredient to see possible outcomes, practical guidance and risks.

```sh
./gradlew -q describeTransformation -Pingredient="Button Mushroom" -Pmethod="Sautéing" -Pformat=json
./gradlew -q query -Pcatalog=CulinaryFunction -Pfields=name
./gradlew -q renderRecipe -Pfile=recipes/tomato-egg-rice/recipe.json -Pview=timeline
```

A mushroom can brown after evaporation or soften in its juices. Choose the
outcome that fits the dish. An empty rules list indicates a gap in coverage.
Rules use typical ingredient properties and do not account for earlier cooking.

The [recipe workflow](workflows/recipe/dish-to-recipe.md#ingredient-uses-and-food-states)
explains how to record choices and carry intermediate states forward.
Use `renderRecipe` with `-Pview=shopping|equipment|nutrition|preparation|cooking|timeline|image|full`
(choose one value). Every view validates the full plan first and accepts the
same equipment limits and optional Markdown destination as `compileRecipe`.
Only the full view is a standalone recipe for `checkRecipe`.

## Find catalog entries

```sh
./gradlew -q listCatalogs
```

Each row gives the reference type, list task and show task. For example,
`Vegetable  listVegetables  showVegetable` tells you how to find and cite a carrot.

```sh
./gradlew -q listVegetables
./gradlew -q showVegetable -Pname=Carrot
```

The list task prints one canonical name per line. The show task prints all fields by default.
Use the exact type and name in Markdown, such as `[Vegetable: Carrot]`. Names and field keys
are case-sensitive. Quote names containing spaces and use canonical names even if aliases exist.

To retrieve only the information you need, choose one of these options per lookup.

```sh
./gradlew -q showSpice -Pname="Ground Cumin" -Pfield=typicalQuantity
./gradlew -q showCookingMethod -Pname="Pan Roasting" -Pfields=procedure,completionIndicators
```

A single field returns its value. Multiple fields are labelled in request order.
If a lookup fails, list the names again or run the show task without field filters to discover
valid keys. If an item is missing, choose a suitable alternative within the user's constraints
or report the gap. Never invent references.

## Write Markdown manually

1. Establish servings, allergies, dietary needs, available ingredients and equipment, time,
   budget and nutrition goals. State assumptions and clarify unresolved safety constraints.
2. Look up each ingredient, technique and resource you plan to use. Check relevant principles,
   measurement units and safety rules. Catalog entries are independent. Decide how they fit
   together based on the user's needs.
3. Create a new dish directory for a new recipe. Copy the Markdown inside the [recipe template](workflows/recipe/template/recipe.md)'s code
   fence and replace the placeholders. Preserve heading levels, table headers and em dashes.
4. Give each step ingredients or earlier inputs, at least one technique, instructions,
   observable completion indicators and one named output. List equipment wherever used.
   Include heat and duration when applicable.
5. Sum ingredient allocations for the ingredient table. Collect all equipment and consumables
   used across steps in their respective summaries. Account for parallel work in the total time.

For example, step 1 introduces `[Vegetable: Carrot] — 300 g` and outputs `Sliced carrots`.
Step 2 receives that output under `#### Inputs` and introduces only the new oil under
`#### Ingredients`. The recipe total remains 300 g of carrots.

```markdown
#### Inputs
- [Step 1: Sliced carrots] — all

#### Ingredients
- [CookingFat: Olive Oil] — 15 ml
```

## Validate before delivery

Run this example with your recipe's path substituted for the sample path.

```sh
./gradlew -q checkRecipe -Pfile=recipes/cumin-carrots/recipe.md
```

On failure the command exits non-zero. Fix the reported problem and rerun until you see
`Recipe OK: <path>`. The checker validates Markdown structure, references, prior outputs,
equipment sets and ingredient totals. Review the prose, timing, doneness and user constraints
separately. Return the recipe path, validation result and any material assumptions or gaps.

### Safety and nutrition

Catalog coverage is limited. Check authoritative guidance for material safety gaps. A passing
check cannot establish food safety or confirm that a product is available at a local store.

For nutrition estimates, look up profiles separately, for example
`./gradlew -q showNutritionProfile -Pname="Carrot, Raw"`. Match food state and edible mass.
Follow the [workflow](workflows/recipe/dish-to-recipe.md) for scaling. Unknown values are not
zero. Never report a partial nutrient sum as a meal total.

## Extending the catalog

- Define a value in its own Kotlin file under `src/main/kotlin/com/onionloop/catalog/`.
  Register it in the corresponding catalog's ordered list. Keep names unique within that catalog.
- Use the existing models in `model/`. Ingredient categories share Ingredient and method categories share
  `Technique`. Maintain culinary relationships in `relationships/`.
- Define each technique as a `data object` extending `CookingTechnique` in the shared
  `com.onionloop.catalog.techniques` package. Use the appropriate category directory and
  register the object in its method catalog. Only `name` and `description` are mandatory.
  Reference the objects directly in `Appliance.functions`. Query output uses their catalog names.
  When a method lists an `alternative` capability, it can replace the entire `required` set.
- Attach nutrition records directly in the ingredient definition, for example
  `nutritionProfiles = listOf(whiteRiceDry, whiteRiceCooked)`. Each state must be unique.
  For a food without data, set `nutritionProfiles = emptyList()` and provide a nonblank
  `nutritionUnavailableReason`. The NutritionProfile catalog is derived automatically.
  Kotlin callers can access `chickenEgg.nutritionProfiles` directly.
  Add sourced count or volume equivalents in `relationships/Portions.kt` when available.
  Every ingredient needs an entry in `relationships/Planning.kt`.
- List each recipe in `catalog/recipes/` so that `query` can find it. Keep its portions, time
  and perishables in step with the recipe file.
- For a new catalog, register ingredient catalogs in `ingredientCatalogs` and other catalogs in `Registry.catalogs` and its singular and plural tokens to
  `src/main/resources/catalogs.txt` in the same order. Gradle registers both commands from that file.
- Include sources for nutrition and safety data. Record the food state, reference mass and units
  for each micronutrient. Check the jurisdiction and review date of safety advice.

After catalog changes, run the following checks.

```sh
./gradlew -q checkCatalogs
./gradlew -q checkKnowledge
./gradlew -q checkRecipe -Pfile=recipes/cumin-carrots/recipe.md
```

## Nutrition data provenance

The additional composition records use [USDA Standard Reference release 28](https://fdc.nal.usda.gov/download-datasets/)
with NDB numbers from [the SR28 data mirror](https://github.com/maxsu/USDA-SR28).
Match FOOD_DES and NUT_DATA on the NDB number. Values per 100 g use nutrient
codes 208 (kcal), 203 (protein), 204 (fat), 205 (carbohydrate), 269 (sugars),
291 (fibre), 606 (saturated fat), 307 (sodium), 601 (cholesterol), 301 (calcium),
303 (iron), 306 (potassium) and 401 (vitamin C). WEIGHT supplies estimated
edible portions. A kitchen cup in those estimates is approximated as 240 ml.
Rice vinegar uses [MEXT 17016](https://fooddb.mext.go.jp/details/details.pl?ITEM_NO=17_17016_7).
The microwave jasmine rice profile averages two plain pouch labels, leaving
less-than values unknown. Other microwave grain proxies use plain cooked grains.

Review `basis`, `foodState` and `source` before using a value. A proxy can differ
in variety, cut, moisture, sugar, fat or sodium. Product labels and national
databases may also define carbohydrate differently. Use a consistent basis for
comparisons. `checkKnowledge` counts ingredients with at least one profile,
including proxies. This does not guarantee completeness for every nutrient or state.
