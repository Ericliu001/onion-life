# Request to meal plan

Plan several days of meals, by batch cooking or a different dish each day, without wasting food.

Start with the request, the food at home and the days to cover. Return a
day-by-day plan, a shopping list and a use-up list. Onion Life provides recipes
and cooking knowledge. The calling agent makes the plan, does the arithmetic and
keeps user preferences. Keep the plan in conversation unless the user wants a file.

For convenience foods, check storageType alongside keepsOpened and the package instructions. Use actual portions when comparing nutrition and planning leftovers.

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
2. **Choose dishes as a set.** Search the recipe list first, then design new dishes
   with [RequestToDish](request-to-dish.md). If a dish leaves part of a pack,
   choose a second dish that uses the rest. Each ingredient's `useUp` field has ideas.
   Vary flavours and textures between days.

   ```sh
   ./gradlew -q query -Pcatalog=Recipe -Pfields=name,portions,totalMinutes,planningRole,perishables,leftovers
   ./gradlew -q query -Pcatalog=Recipe -Pwhere='perishables=Tofu' -Pfields=name,file,leftovers
   ./gradlew -q query -Pcatalog=Recipe -Pwhere='leftovers=FREEZES' -Pfields=name,portions,leftoverTip
   ```

   `planningRole` marks a `COMPLETE_MEAL`, a `BASE` to build on, a `SIDE` or a
   `PANTRY_MEAL`. `leftovers` is `EAT_FRESH`, `FRIDGE` or `FREEZES`.
3. **Order the days.** Look up how each ingredient keeps. Cook `USE_FIRST` food in
   the first two days, `MIDWEEK` food by about day four and `KEEPS_WELL` food any time.
   Once a pack is opened or cut, `keepsOpened` applies from that day. Put quick
   meals on busy days. A use-by date overrides this order. Freeze raw food
   before that date if its day falls later and `freezing` allows it.

   ```sh
   ./gradlew -q query -Pcatalog=Ingredient -Pnames='Spinach|Cabbage|Tofu' -Pfields=name,keeps,keepsOpened,soldAs,afterOpening,freezing,freezingTip,useUp
   ```
4. **Place every cooked portion.** Give each one a day and a meal before settling
   the batch size. Apply the [storage limits](#storage-limits). Freeze portions
   for later days on the day of cooking, rather than when the fridge limit arrives.
   Choose dishes that reheat well. Crisp coatings soften, so keep sauces and
   crunchy toppings separate or cook those dishes fresh.
5. **Leave room for change.** For plans of four days or more, include one `PANTRY_MEAL`
   or frozen meal. It can move if the user eats out.
6. **Add up the shopping.** Get each recipe's quantities, multiply by the
   batches cooked, then subtract food at home. Round up to pack sizes the user
   can buy. Ask or state an assumption if sizes are unknown.

   ```sh
   ./gradlew -q renderRecipe -Pfile=recipes/tomato-egg-rice/recipe.json -Pview=shopping
   ```

   Read the ingredients table in `recipe.md` if a recipe has no JSON. Keep g
   and ml separate unless you know the weight of that volume. Check whether rice
   is listed cooked or dry. Most rice bowl recipes here list cooked rice. Divide by
   the multiple in `cookedYield` to get the dry amount to buy.
7. **Give the remainder a use.** Assign what is left of each perishable pack to
   a meal, a snack or the freezer. If it has no use, buy a smaller amount, swap
   the dish or tell the user.

Write missing recipes with [DishToRecipe](dish-to-recipe.md). Write a batch recipe
at its full serving count, since cooking times and pan space do not scale evenly.
Track split portions in the meal plan.

## Storage limits

Read the current limits before placing portions. They cover cooling, the fridge,
rice and pasta, freezing and reheating.

```sh
./gradlew -q query -Pcatalog=FoodSafetyRule -Pwhere='category=Leftovers' -Pfields=name,applicability,requirements,source
```

The rules follow New South Wales advice. Check local guidance elsewhere. Use stricter
advice for people at higher risk, such as those who are pregnant, older, very young or
have weakened immunity.

A mixed dish takes the shortest limit of its parts, counted from when its oldest cooked
part was made. A curry stored with rice has 2 days. Without a freezer,
cook again within these limits instead of making a larger batch. Follow the pack
label for raw food and opened packs.

Use the storage methods for how to cool, freeze and thaw portions.

```sh
./gradlew -q query -Pcatalog=StorageMethod -Pfields=name,procedure,commonMistakes
```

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
