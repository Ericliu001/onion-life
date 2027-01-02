# Ingredient to meals

Turn one or more ingredients, supermarket discounts or food to use up into meals and one shopping list.

Use this when the food is known but the dishes are open. The calling agent
chooses the meals and does the arithmetic. Retrieve only the context that
helps with the next decision.

## Start with the food

Use the user's message, photo and known preferences. Distinguish food at home
from a purchase under consideration. Check the form, usable amount, pack size,
date and any label instructions. Use shelf prices when available. Ask together
about missing details that change the recommendation, including unresolved
allergies or dietary restrictions. In the aisle, keep questions brief.

Resolve aliases to catalogue names. For example, for discounted tofu in Australia:

```sh
./gradlew -q query -Pcatalog=Ingredient -Pnames='Tofu' -Pmarket=AU -Pfields=name,functions,portion,preparationRequirements,purchaseOptions,keeps,keepsOpened,freezing,freezingTip,useUp -Pformat=json
```

Estimate how many portions fit the household, time available and storage
limits. Give label dates priority. Consider fewer packs or skipping a deal
if the food would go unused.

## Explore dishes and companions

Search registered recipes by canonical ingredient name, including pantry
items. Repeat the filter with a semicolon to require both ingredients.
Search separately if they could go in different meals.

```sh
./gradlew -q query -Pcatalog=Recipe -Pwhere='ingredients=Tofu;ingredients=Soy Sauce' -Pfields=name,file,ingredients,planningRole,portions,totalMinutes,leftovers -Pformat=json
./gradlew -q related -Pcatalog=Recipe -Pname='Chinese tomato and egg rice' -Prelation=ingredients -Pfields=name,functions,tip
```

Check the recipe quantities. A garnish may use very little of a large pack.
Build sides and bases into complete meals. For new ideas or an empty result,
use [RequestToDish](request-to-dish.md). Explore how a technique changes the
food and what other ingredients could contribute to the dish.

```sh
./gradlew -q describeTransformation -Pingredient=Tofu -Pmethod='Air Frying' -Pformat=json
./gradlew -q query -Pcatalog=Ingredient -Pwhere='functions=CRUNCH' -Pfields=name,functions,tip
```

Choose functions to explore based on the dish. An empty transformation
result means coverage is missing. Check the user's equipment and time.

## Plan one shop

Compare candidate dishes together. Look for purchases that work across
meals while varying flavour, texture or technique. Compare the actual shelf
sizes with the quantities needed. Check alternatives if a pack leaves a
large remainder.

```sh
./gradlew -q query -Pcatalog=Ingredient -Pnames='Broccoli|Cucumber|White Rice' -Pmarket=AU -Pfields=name,purchaseOptions,soldAs,keepsOpened,afterOpening,freezing,useUp,cookedYield -Pformat=json
```

Follow [RequestToMealPlan](request-to-meal-plan.md) for pack arithmetic,
storage checks and portion scheduling. For new dishes use
[DishToRecipe](dish-to-recipe.md) to settle quantities before adding them up.
Include every required item, even cooking oil and seasonings. Deduct confirmed
stock once and separate uncertain pantry items for the shopper to check.
Compare the extra checkout spend using whole packs. Identify missing prices
and keep estimates separate from known costs.

## Reply in the aisle

Lead with what to buy, including the proposed deal, pack counts and sizes
grouped by supermarket section. Give the meals and servings, what to use
first and the plan for any surplus. Defer full instructions until requested.
If another special appears, keep track of what is already in the trolley,
reconsider the dishes and show what to add, remove or change alongside the
updated list.
