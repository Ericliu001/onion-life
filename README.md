# Onion Life

Onion Life helps agents plan recipes from independent Kotlin catalogs. The agent chooses
the dish and writes the steps. Kotlin resolves references, combines quantities, calculates
time and nutrition, and validates the generated Markdown.

## Start here

Use JDK 17 and the Gradle wrapper from the repository root. The first run downloads dependencies,
including SnakeYAML Engine. Once cached, add `--offline`. Use `-q` for plain text.

For a recipe request, read the [workflow](workflows/recipe/create-recipe.md). Start with the
inventory and local preferences, then look up the chosen items together.

```sh
./gradlew -q getInventory
./gradlew -q getRecipeContext \
  -Pingredients="Egg,Tomato,Rice,Soy Sauce" \
  -Pequipment="Frying Pan,Rice Cooker" \
  -Pmethods="Scrambling,Stir Frying"
```

Write a YAML plan like [tomato and egg rice](recipes/tomato-egg-rice/recipe.yaml).
This command regenerates the [validated recipe](recipes/tomato-egg-rice/recipe.md).
Omit `-Pout` to preview the Markdown without writing a file.

```sh
./gradlew -q compileRecipe -Pfile=recipes/tomato-egg-rice/recipe.yaml \
  -Pout=recipes/tomato-egg-rice/recipe.md
```

Both planning commands read the optional, Git-ignored `preferences.yaml` in the project root.
See the [example profile](workflows/recipe/preferences.example.yaml) or select a different
file with `-Pprofile=path/to/profile.yaml`. Preferences appear in planning output only.
They guide the agent and do not enforce allergy or dietary restrictions.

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
3. Create a new dish directory for a new recipe. Copy the Markdown inside the template's code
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
Follow the [workflow](workflows/recipe/create-recipe.md) for scaling. Unknown values are not
zero. Never report a partial nutrient sum as a meal total.

## Extending the catalog

- Define a value in its own Kotlin file under `src/main/kotlin/com/onionloop/catalog/`.
  Register it in the corresponding catalog's ordered list. Keep names unique within that catalog.
- Use the ten models in `model/`. Ingredient categories share Ingredient and method categories share
  Technique. Keep relationships and quantities in recipes. Do not add links between catalog entries.
- For a new catalog, add its object to Registry and its singular and plural tokens to
  `src/main/resources/catalogs.txt` in the same order. Gradle registers both commands from that file.
- Include sources for nutrition and safety data. Record the food state, reference mass and units
  for each micronutrient. Check the jurisdiction and review date of safety advice.

After catalog changes, run the following checks.

```sh
./gradlew -q checkCatalogs
./gradlew -q checkRecipe -Pfile=recipes/cumin-carrots/recipe.md
./gradlew test
```
