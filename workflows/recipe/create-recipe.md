# Create a recipe

Choose the [decision query](../../README.md#request-context-for-one-decision) that resolves
the current uncertainty. Keep the ingredient list, equipment and priorities consistent between
calls. There is no required sequence of decisions.

1. Start with cooking context. Use the current request over saved preferences. Omit ingredients
   for open discovery or specify known ingredients and equipment. Clarify unresolved safety
   constraints. The catalog describes supported items, not the user's pantry.

   ```sh
   ./gradlew -q getCookingContext -Pdecision=PLAN_DISH -Pingredients="Egg,Rice" \
     -Pequipment="Frying Pan,Stovetop,Spatula" -PmaxIngredients=5 -PmaxCookingVessels=1
   ```

   Pass the same equipment and profile options to discovery, compilation and review.
   For an appliance limit use `-Pequipment="Microwave,Air Fryer"`. Confirm the remaining
   tools under `needs` and list them in the relevant steps. Add `-PstrictEquipment=true`
   only for a complete inventory including utensils and cookware. Check transformations
   and handling advice before choosing how to prepare each ingredient.

   When a choice needs more information, ask a narrower question.

   - Use `SELECT_INGREDIENTS` for a missing function or `BALANCE_FLAVOUR` to check what the
     existing ingredients already contribute. Taste intensity depends on amounts.
   - Use `SELECT_COOKING_METHOD` to compare treatments for a component. Use
     `PLAN_PREPARATION` with `-Pmethods="Air Frying"` once a technique is chosen.
   - Use `SIMPLIFY_RECIPE` to look for ways to reduce work. Check that any substitution
     preserves the functions the dish actually needs.

   Invent a simple dish. Look for ways to get more from ingredients already selected, such
   as varying cuts or adding an aromatic in two stages. Consider an extra ingredient only
   if its flavour, texture or nutritional contribution justifies the work. Alternatives
   are optional. Preserve essential functions. Check remaining equipment needs, cooking
   time for staples, cleanup and ingredient precautions. Use `-Pfunctions=ACIDITY,CRUNCH`
   to explore a specific idea. Use `getRecipeContext` for additional details only if needed.

2. Write `recipes/<slug>/recipe.yaml`. See the [complete example](../../recipes/tomato-egg-rice/recipe.yaml).
   Enter the creative decisions and step allocations only.

   ```yaml
   name: Thinly sliced carrots
   servings: 2
   profiles:
     Carrot: Carrot, Raw
   steps:
     - method: [Washing, Slicing]
       ingredients: {Carrot: 200 g}
       equipment: [Kitchen Scale, Chef's Knife, Chopping Board]
       minutes: 3
       instructions: Wash, trim and weigh the carrots. Slice into thin rounds.
       done: The slices are even and free of grit.
       output: Carrot rounds
   ```

   If scheduling or equipment use is uncertain, use `PLAN_EXECUTION` with the complete
   `-Pfile` and an optional `-Pstep`. Use `REVIEW_RECIPE` for whole-dish constraints and
   nutrition coverage. Correct issues in the YAML before compiling.

3. Compile with `./gradlew -q compileRecipe -Pfile=recipes/<slug>/recipe.yaml`.
   Add `-Pout=recipes/<slug>/recipe.md` to write or replace the Markdown after validation.
   Edit the YAML when making changes. Review the result for taste, doneness, timing,
   food safety and user constraints. Report the path, validation result and material gaps.

The workflow ends with compilation and delivery. `evaluateRecipe` and other analysis
commands are available separately if requested.

## Plan fields

- Use a positive integer for servings and an optional one-line description. Each step needs
  a method, positive integer minutes, instructions, a done indicator, an output name and
  ingredients or inputs. Cooking methods also need heat. An optional title replaces the
  method name in the heading. Instructions may be a single sentence or a list of lines.
- List all resources under `equipment`, including measuring tools and consumables.
  Use `safety` and `principles` for relevant catalog entries. These fields and `method`
  accept single names or lists. Use one line per string and quote YAML special characters.
- Allocate each ingredient when introduced. Use Australian units or `each`.
  The ingredients table doubles as a shopping list, summed in g, ml or each.
  Pass outputs by step number, e.g. `inputs: [1, 2]`. Each prior output is consumed once in full.
  For split portions use the manual workflow below.
- Steps run sequentially by default. Use `startMinute: 0` or another nonnegative integer
  to overlap independent work. Inputs must be ready by that minute. Compilation rejects overlapping use of a single appliance except the stovetop. Check basket size and burner capacity yourself. Preparation sums non-cooking steps, cooking sums steps with a cooking method,
  and elapsed time ends when the last step finishes.
- Optional `activeMinutes` records hands-on work from zero through the step duration.
  Leave it out if uncertain. Whole-recipe active and passive minutes require all steps to
  specify it. Parallel steps can have conflicting attention or cookware requirements.
- For nutrition, map ingredient names to matching catalog names in `profiles`. Choose the
  correct food state. Alternatively, give the state suffix for a known profile, e.g.
  `states: {Rice: Cooked, Tomato: Raw}`. Check that the profile describes the actual input,
  including product type, preparation and salt content. Unknown or conflicting states fail.
  Use edible mass for each ingredient. For volume or count, provide
  the total edible weight separately, e.g. `weights: {Egg: 100 g}` for two weighed eggs.
  Missing mappings or weights suppress totals. Unknown nutrient values stay unknown.
  The estimates assume all measured ingredients are consumed.

## Manual Markdown workflow

1. Establish servings, dietary restrictions, allergies, nutritional goals, time, budget, location,
   ingredients and available equipment. State assumptions. Clarify any unresolved safety constraint.
2. Run `./gradlew -q listCatalogs`. Use the listed discovery tasks to shortlist ingredients, tools,
   appliances, consumables, techniques, principles and relevant safety rules.
3. Look up each chosen name with its show task, for example
   `./gradlew -q showVegetable -Pname=Carrot -Pfields=preparation,cookingBehaviour`.
   Use the exact reference type and name. If a required item is missing, choose an appropriate
   catalog alternative within the user's constraints or report the gap. Never invent references.
4. Design the sequence. Decide cuts, quantities, equipment, timing and doneness from the retrieved
   knowledge. Consider flavour, texture, equipment capacity and food safety. Check authoritative
   guidance for material safety gaps before recommending a procedure.
5. Write `recipes/<dish-slug>/recipe.md` using [the template](template.md). Use a new slug for
   a different recipe. Include every resource at the step where it is used. Introduce ingredients
   once per allocation. Use earlier outputs for subsequent processing. State how much of a split
   output is used and account for the rest. Merge independent branches by listing their inputs.
6. Sum ingredient allocations for the table and collect equipment and consumables across steps.
   Account for overlapping work in elapsed time. Include storage advice when relevant.
7. If estimating nutrition, look up matching profiles independently. Match food state and edible
   mass, multiply each value by edible grams divided by reference grams, sum and divide by servings.
   Document missing coverage. Omit unsupported estimates. Do not assume volume equals mass.
8. Run `./gradlew -q checkRecipe -Pfile=recipes/<dish-slug>/recipe.md`. Fix errors and rerun.
   Separately review the instructions against the user's constraints, quantities, equipment,
   heat, timings, safety and completion indicators. Passing structural checks does not certify these.
