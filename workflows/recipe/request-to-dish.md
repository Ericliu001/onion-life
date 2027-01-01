# Request to dish

Design a dish in collaborative, guided or autonomous mode, balancing flavour, texture and effort.

Start with the request, ingredients on hand or a dish the user wants to change.
Return a concept, or carry it directly into [DishToRecipe](dish-to-recipe.md)
when the user wants cooking instructions. Keep the concept in conversation unless
the user wants a saved design. The [dish template](template/dish.md) is optional.

For quick dishes, query storageType, processing and preparationRequirements. Compare hands-on prep with actual cooking time. Check package requirements before choosing an appliance.

## Decide how to involve the user

Infer the mode from the request. Skip a mode-selection question. Change course
if the user asks for more control or delegates the remaining choices.

- **Collaborative (default)** — Ask a short question when the answer would
  materially change the dish and you cannot infer it. Proceed directly when
  the direction is clear. A quick lunch request may need no questions.
- **Autonomous** — For "surprise me" or "you decide", choose the direction and
  resolve ordinary gaps with reasonable assumptions. Mention consequential ones.
- **Guided** — Explain the trade-off at each major decision and let the user
  choose before building on it. Offer a recommendation with a reason.

In every mode, use known answers and respect explicit constraints. Clarify
unresolved safety issues before relying on an assumption. Keep preferences
with the calling agent. Never save a user profile in the recipe.

Ask at the point of decision. Offer concrete alternatives and leave room for
another answer. Wait for the reply before committing to a dependent choice.
Carry the answer forward and revisit earlier choices only if it changes them.
Skip questions about small seasoning or presentation details unless requested.

## Design the dish

Use the [catalog commands](../../README.md#compose-a-dish) where they help.
These are decisions to make as needed, in whatever order fits the request.

1. **Find the constraint that matters most.** Start from known time, servings,
   ingredients, dietary needs, equipment and budget. If using up leftovers is
   the goal, ask what needs using before suggesting purchases.
2. **Choose the eating experience.** Pick a foundation and describe the
   intended bite. Given chicken, rice and cucumber, ask "Would you prefer
   crispy chicken with cool cucumber or a saucy chicken and rice bowl?"
   Skip this choice if the user already asked for crispy chicken.
3. **Work backwards from that outcome.** Check method requirements with
   `related` and likely results with `describeTransformation`. If crispness
   depends on equipment, ask which suitable appliance is available. An empty
   rule list means coverage is missing. Account for earlier cooking and
   identify what could undo the result, such as sauce soaking a crisp crust.
4. **Balance the dish.** Give each ingredient a purpose. Use `query` on
   Ingredient functions to find a missing quality. Avoid adding ingredients
   merely to fill every role.
5. **Check the effort.** Compare hands-on work, elapsed time, purchases and
   cleanup with the benefit of each extra step. Reuse a pan or overlap
   independent work when feasible. If the brief cannot fit, explain the
   conflict and offer a concrete change. For a ten-minute rice bowl, check
   whether cooked rice is available before promising the timing.

## Finish

For an idea request, describe the dish and the few choices that make it work.
For a recipe, pass on the chosen ingredients, desired transformations, constraints
and important assumptions. Continue without a separate approval step unless
requested. Retrieve the next workflow with `./gradlew -q showWorkflow -Pname=DishToRecipe`.
