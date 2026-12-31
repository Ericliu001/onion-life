# Create a recipe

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
