# Dish to recipe

Turn a dish concept or direct request into a timed recipe, then compile and validate it.

1. Start with the chosen dish, any design notes and the user's latest answers.
   If the dish is already clear, proceed directly. For open creative decisions
   follow [RequestToDish](request-to-dish.md) in the same interaction mode.
   No saved concept is required. Preserve agreed choices and ask only about
   new material uncertainties, such as unavailable equipment that changes
   the intended texture. Clarify unresolved safety constraints.
   Use the [catalog queries](../../README.md#start-here) to check ingredient
   names, transformations and equipment. Translate the desired outcomes into
   observable completion cues. Check elapsed time, hands-on work and cleanup
   against the brief.

2. Write `recipes/<slug>/recipe.json`. See the [complete example](../../recipes/tomato-egg-rice/recipe.json).
   Enter the creative decisions and step allocations only.

   ```json
   {
     "name": "Thinly sliced carrots",
     "servings": 2,
     "profiles": {"Carrot": "Carrot, Raw"},
     "steps": [
       {
         "method": ["Washing", "Slicing"],
         "ingredients": {"Carrot": "200 g"},
         "equipment": ["Kitchen Scale", "Chef's Knife", "Chopping Board"],
         "minutes": 3,
         "instructions": "Wash, trim and weigh the carrots. Slice into thin rounds.",
         "done": "The slices are even and free of grit.",
         "output": "Carrot rounds"
       }
     ]
   }
   ```

3. Compile with `./gradlew -q compileRecipe -Pfile=recipes/<slug>/recipe.json`.
   Add `-Pout=recipes/<slug>/recipe.md` to write or replace the Markdown after validation.
   Edit the JSON when making changes. Review the result for taste, doneness, timing,
   food safety and user constraints. Report the path, validation result and material gaps.
   To make a recipe in this repository searchable for meal plans, add an entry under
   `src/main/kotlin/com/onionloop/catalog/recipes/` and register it in `Recipes.kt`.

## Ingredient uses and food states

Keep a simple quantity such as `"Tomato": "250 g"` or expand an allocation
inside a step to explain why and how you are using it. For example, the first
step of the tomato and egg rice recipe includes these fields.

```json
{
  "method": ["Washing", "Slicing"],
  "ingredients": {
    "Tomato": {
      "quantity": "250 g",
      "roles": ["ACIDITY", "MOISTURE"],
      "preparation": ["Washing", "Slicing"],
      "desiredOutcome": "Juicy sauce with some distinct wedges"
    }
  },
  "output": "Tomato wedges",
  "outputState": {
    "texture": "firm",
    "moisture": "juicy",
    "appearance": "Red wedges about 2 cm wide."
  }
}
```

- Only `quantity` is required inside an expanded allocation. Choose roles from
  `query -Pcatalog=CulinaryFunction`. The ingredient's catalog functions are suggestions.
  Preparation must reference preparation or processing methods listed in this step.
- Use `describeTransformation -Pingredient=Tomato -Pmethod=Sautéing` to explore
  possible results. Pick an outcome and write the instructions and observable
  completion cues yourself. Consider how previous steps changed the ingredient.
- Optional `outputState` describes the whole step output. Supply one or more of
  `texture` (one or several descriptions), `temperature`, `moisture` and `appearance`.
  Referencing a step as an input brings its state into the receiving step.
  Describe the new state explicitly. The compiler does not predict changes.
  Top-level `states` still selects nutrition profiles only.
- For a food image prompt, put visible colours and plating in the final
  `appearance`. The image view falls back to the final output and completion cue.
  The preparation view retains complete steps that include preparation or processing,
  including any cooking in those steps. Follow the timeline for ordering.

## Plan fields

- Use a positive integer for servings and an optional one-line description. Each step needs
  a method, positive integer minutes, instructions, a done indicator, an output name and
  ingredients or inputs. Cooking methods also need heat. An optional title replaces the
  method name in the heading. Instructions may be a single sentence or a list of lines.
- List all resources under `equipment`, including measuring tools and consumables.
  Use `safety` and `principles` for relevant catalog entries. These fields and `method`
  accept single names or lists. Keep each string on one line and use unique object keys.
- Allocate each ingredient when introduced. Use Australian units or `each`.
  The ingredients table doubles as a shopping list, summed in g, ml or each.
  Pass outputs by step number, e.g. `"inputs": [1, 2]`. Each prior output is consumed once in full.
  For split portions use the manual workflow below.
- Steps run sequentially by default. Use `"startMinute": 0` or another nonnegative integer
  to overlap independent work. Inputs must be ready by that minute. Compilation rejects overlapping use of a single appliance except the stovetop. Check basket size and burner capacity yourself. Preparation sums non-cooking steps, cooking sums steps with a cooking method,
  and elapsed time ends when the last step finishes.
- Optional `activeMinutes` records hands-on work from zero through the step duration.
  Leave it out if uncertain. Whole-recipe active and passive minutes require all steps to
  specify it. Parallel steps can have conflicting attention or cookware requirements.
- For nutrition, map ingredient names to matching catalog names in `profiles`. Choose the
  correct food state. Alternatively, give the structured state for a known profile, e.g.
  `"states": {"Rice": "Cooked", "Tomato": "Raw"}`. Check that the profile describes the actual input,
  including product type, preparation and salt content. Unknown or conflicting states fail.
  Use edible mass for each ingredient. For volume or count, provide
  the total edible weight separately, e.g. `"weights": {"Egg": "100 g"}` for two weighed eggs.
  Missing mappings or unresolved weights suppress totals. Unknown nutrient values stay unknown.
  The estimates assume all measured ingredients are consumed.

## Nutrition inputs

Use the food state at weighing time. Select a profile explicitly for ambiguous
foods. The compiler accepts one state per ingredient per recipe. A single
matching profile can be inferred except when a cooked profile requires an
explicit decision for a food sold uncooked. Inspect the selected state in the output.
When a portion estimate exists for the unit and state, the compiler can use it.
Measured `weights` override that estimate for count and volume inputs.

A top-level `labels` object can supply recipe-specific values. For example, if
a panel gives 8 g protein and 180 kcal per 125 g of dumplings, use this fragment.

```json
{
  "labels": {
    "Frozen Pork Dumplings": {
      "reference": "125 g",
      "state": "unprepared",
      "energyKcal": 180,
      "proteinGrams": 8
    }
  }
}
```

Use one of `labels`, `profiles` or `states` per food. Use a measured mass or
volume matching the panel. A label replaces the entire catalog panel in this recipe.
Use `energyKj` or `energyKcal`, `proteinGrams`, `carbohydrateGrams`, `sugarGrams`,
`fatGrams`, `saturatedFatGrams`, `fibreGrams`, `sodiumMg` and `cholesterolMg`.
Omit unavailable or less-than values. Never use a partial sum as the recipe total.
For drained or cooked portions measure the actual edible amount.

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
5. Write `recipes/<dish-slug>/recipe.md` using [the template](template/recipe.md). Use a new slug for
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
