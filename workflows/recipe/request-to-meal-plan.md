# Request to meal plan

Plan several days of meals, by batch cooking or a different dish each day, without wasting food.

Start with the request, the food at home and the days to cover. Return a
day-by-day plan, a shopping list and a use-up list. Onion Life provides recipes
and cooking knowledge. The calling agent makes the plan, does the arithmetic and
keeps user preferences. Keep the plan in conversation unless the user wants a file.

## Settle the brief

Use the interaction modes in [RequestToDish](request-to-dish.md#decide-how-to-involve-the-user).
Use known answers first and ask the remaining questions together.

- **People and days** — Who is eating, which days, and which days are busy or out.
- **Food at home** — What needs using, how much, and any use-by dates.
- **Limits** — Allergies, dietary needs, equipment, budget and cooking time.
  Clarify unresolved allergies and safety needs before choosing dishes.
- **Freezer** — Whether there is space for cooked portions.

Plan dinners unless asked otherwise, and offer leftovers as lunches. State any
other assumption that changes the plan.

## Choose a style

Infer the style from the request. Use the mix if nothing points elsewhere.

- **Batch** — "Meal prep" or little weekday time. Cook one or two dishes and eat
  them over several meals.
- **Different every day** — "Something new each night". Cook daily from a small
  set of shared ingredients.
- **Mix (default)** — Cook a base such as rice once, then change the dish around it.

## Build the plan

1. **Use what is there.** List food at home by use-by date. Give the soonest
   items a meal before adding purchases.
2. **Choose dishes as a set.** Look in `recipes/` first, then design new dishes
   with [RequestToDish](request-to-dish.md). If a dish leaves part of a pack,
   choose a second dish that uses the rest. Vary flavours and textures between
   days. Query ingredient functions for alternatives.

   ```sh
   ./gradlew -q query -Pcatalog=Ingredient -Pwhere='functions=PROTEIN' -Pfields=name,storage
   ```

3. **Order the days.** Cook fragile food first, such as leafy greens, tender herbs,
   mushrooms, and fresh meat and fish. Keep cabbage, carrots, eggs, tins and frozen
   food for later. Put quick meals on busy days. A use-by date overrides
   this order. Freeze raw food before that date if its day falls later.
4. **Place every cooked portion.** Give each one a day and a meal before settling
   the batch size. Apply the [storage limits](#storage-limits). Freeze portions
   for later days on the day of cooking, rather than when the fridge limit arrives.
   Choose dishes that reheat well. Crisp coatings soften, so keep sauces and
   crunchy toppings separate or cook those dishes fresh.
5. **Leave room for change.** For plans of four days or more, include one meal made
   from pantry or frozen food. It can move if the user eats out.
6. **Add up the shopping.** Get each recipe's quantities, multiply by the
   batches cooked, then subtract food at home. Round up to pack sizes the user
   can buy. Ask or state an assumption if sizes are unknown.

   ```sh
   ./gradlew -q renderRecipe -Pfile=recipes/tomato-egg-rice/recipe.json -Pview=shopping
   ```

   Read the ingredients table in `recipe.md` if a recipe has no JSON. Keep g
   and ml separate unless you know the weight of that volume. Check whether rice
   is listed cooked or dry, and buy dry rice for the cooked amount needed.
7. **Give the remainder a use.** Assign what is left of each perishable pack to
   a meal, a snack or the freezer. If it has no use, buy a smaller amount, swap
   the dish or tell the user.

Write missing recipes with [DishToRecipe](dish-to-recipe.md). Write a batch recipe
at its full serving count, since cooking times and pan space do not scale evenly.
Track split portions in the meal plan.

## Storage limits

These limits follow [NSW Food Authority leftovers advice](https://www.foodauthority.nsw.gov.au/node/23948),
reviewed 2027-01-01. Check local guidance outside Australia. Use stricter advice
for people at higher risk, such as those who are pregnant, older, very young or
have weakened immunity.

| Food or step | Limit |
|---|---|
| Cooling | Divide into small portions and refrigerate or freeze within 2 hours |
| Leftovers in the fridge | Eat within 3 days, kept below 5°C |
| Cooked rice and pasta in the fridge | Eat within 2 days and reheat only once |
| Frozen leftovers | Up to 3 months. Thaw in the fridge and use within 24 hours |
| Reheating | Steaming hot throughout, at least 60°C. Stir food heated in a microwave |

A mixed dish takes the shortest limit of its parts, counted from when its oldest cooked
part was made. A curry stored with rice has 2 days. Without a freezer,
cook again within these limits instead of making a larger batch. Follow the pack
label for raw food and opened packs.

## Check before replying

- Every planned meal has a dish and enough portions.
- Every cooked portion is eaten within its limit or frozen on cooking day.
- Every perishable pack is used up or has a stated use.
- Shopping totals match the recipes, less the food at home.
- Dishes fit the user's allergies, equipment and time on that day.

Fix any failure and check again. Onion Life validates recipes, not meal plans.

## Finish

Give the user these three parts, with any assumptions.

1. **Plan**

   | Day | Meal | Dish | Cook or reheat | Store for later |
   |---|---|---|---|---|
   | Mon | Dinner | Lentil curry | Cook 4 portions | 1 in the fridge for Tue, 2 in the freezer |
   | Tue | Lunch | Lentil curry | Reheat 1 portion | — |

2. **Shopping list** — Amount to buy, grouped by type of food. Leave out what is at home.
3. **Use-up list** — Each leftover amount, its use and the day.

Offer full recipes for the chosen dishes. If plans change, ask what was eaten and
what is left. Keep the dates of cooked food, reorder the remaining days and repeat
the checks. Freeze a portion only if it is still within its fridge limit.
