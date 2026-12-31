# Onion Life

Onion Life helps agents plan recipes from independent Kotlin catalogs. The agent chooses
the dish and writes the steps. Kotlin resolves references, combines quantities, calculates
time and nutrition, and validates the generated Markdown.

## Start here

Use JDK 17 and the Gradle wrapper from the repository root. The first run downloads dependencies,
including SnakeYAML Engine. Once cached, add `--offline`. Use `-q` for plain text.

For a recipe request, follow the [agent workflow](workflows/recipe/create-recipe.md).
Aim for the most flavour and texture from the fewest practical operations. The normal
workflow uses two commands.

1. Ask for cooking context. Start with ingredients you have or omit them for open discovery.

   ```sh
   ./gradlew -q getCookingContext -Pingredients="Egg,Rice" \
     -PmaxActiveMinutes=10 -PmaxIngredients=6 -PmaxCookingVessels=1
   ```

2. Write a YAML plan like [tomato and egg rice](recipes/tomato-egg-rice/recipe.yaml).
   Compile and validate it in one call. Omit `-Pout` for a preview.

   ```sh
   ./gradlew -q compileRecipe -Pfile=recipes/tomato-egg-rice/recipe.yaml \
     -Pout=recipes/tomato-egg-rice/recipe.md
   ```

The sample recipe takes 13 elapsed minutes with rice already cooked. Its hands-on time is
unspecified. The first command shows an independent planning request.

## Optional discovery and review

These queries are independent. Agents can go straight from cooking context to compilation.
Add `-Pformat=json` to any of the new planning and analysis tasks for structured output.

```sh
./gradlew -q findIngredients -Pfunctions="ACIDITY,CRUNCH,FRESHNESS" -PmaxPrepMinutes=3 -Pexclude="Lime"
./gradlew -q findMethods -Pbenefits=AROMATIC_DEPTH -PmaxEffort=LOW -Pequipment="Frying Pan"
./gradlew -q findEquipment -Pmethod="Stir Frying"
./gradlew -q evaluateRecipe -Pfile=recipes/tomato-egg-rice/recipe.yaml -Pformat=json
./gradlew -q compareRecipes -Pfiles=recipes/tomato-egg-rice/recipe.yaml,src/test/resources/recipes/apple-cucumber.yaml
```

- `findIngredients` ranks full and partial function matches by match count and then estimated
  prep time. `getCookingContext` also considers variety when no functions are specified.
  Results are alternatives. `-Plimit` controls how many are shown. Use the
  [function enum](src/main/kotlin/com/onionloop/knowledge/Ingredients.kt) for accepted names.
- Prep estimates cover one serving before cooking. `maxPrepMinutes` filters individual additions.
  Active and elapsed limits bound estimated prep during discovery. Check the actual cooking
  schedule separately. `maxIngredients` counts distinct ingredients and `maxCookingVessels`
  counts distinct cookware entries. Time estimates and function tags are heuristics.
- Equipment queries group alternatives by capability. Supplying equipment narrows methods
  by their primary resource. Read `needs` for anything still required.
- For a narrower report, use `evaluateEffort`, `evaluateNutrition` or `suggestSimplifications`
  with the same `-Pfile`. Comparison returns separate reports in input order. Review per-serving
  nutrition alongside whole-recipe effort. There is no overall taste score.

Planning reads the optional Git-ignored `preferences.yaml` or `-Pprofile=path/to/profile.yaml`.
See the [example](workflows/recipe/preferences.example.yaml). Command options override matching
constraints except that exclusions are combined. Cuisine and priorities guide the agent. Exclusions match catalog names and aliases.
Check allergens, dietary requirements, equipment and availability separately. Compilation only
validates the recipe structure and references.

The original `getInventory` and `getRecipeContext` commands remain available for full inventory
and detailed batch lookups.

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
- Use the existing models in `model/`. Ingredient categories share Ingredient and method categories share
  Technique. Keep catalog entries independent.
  Register function tags and preparation estimates under `knowledge/`, method requirements
  in `Techniques.kt` and applicable principle conditions in `Principles.kt`. Add nutrition
  mappings in `recipe/RecipeNutrition.kt`. Ingredient discovery uses functions without a
  predefined pairing list.
- For a new catalog, add its object to Registry and its singular and plural tokens to
  `src/main/resources/catalogs.txt` in the same order. Gradle registers both commands from that file.
- Include sources for nutrition and safety data. Record the food state, reference mass and units
  for each micronutrient. Check the jurisdiction and review date of safety advice.

After catalog changes, run the following checks.

```sh
./gradlew -q checkCatalogs
./gradlew -q checkKnowledge
./gradlew -q checkRecipe -Pfile=recipes/cumin-carrots/recipe.md
./gradlew test
```
