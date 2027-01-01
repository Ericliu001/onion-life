# Recipe Markdown format

Copy the fenced content and replace placeholders. Use the exact heading levels, step numbering,
table header, em dash and reference spelling shown. See [cumin carrots](../../../recipes/cumin-carrots/recipe.md)
for a completed recipe.

- Repeat the step block in order. Every step needs Ingredients or Inputs, at least one Technique,
  Instructions, Completion Indicators and one plain Output line. Omit unused sections.
- Put one reference per bullet or table row. Reserve square brackets for references. Use
  `[Kind: Canonical Name]` where Kind is the first column from listCatalogs.
- Use a positive integer, decimal, fraction or ¼, ½, ¾ followed by an Australian measurement
  symbol from listMeasurementUnits or `each`. Use the same physical dimension for each ingredient.
  Sum allocations across steps. Do not count previously prepared food twice.
- Inputs refer to exact prior output names. List several inputs when combining preparations.
  Give each step one output name without a trailing full stop.
- Include heat or temperature and timing when applicable. List equipment again whenever reused.
  For disposable supplies use a Consumables section at both summary and step level.
  Include tools used to measure ingredients. Keep free-form instructions outside reference lists.

```markdown
# <Dish name>

<Description>

## Overview
- Servings — <number>
- Preparation — <duration>
- Cooking — <duration>
- Total — <elapsed time>

## Ingredients

| Ingredient | Quantity |
|---|---|
| [Vegetable: Carrot] | 300 g |

## Equipment
- [KitchenTool: Spatula]
- [KitchenTool: Chef's Knife]
- [KitchenTool: Chopping Board]
- [Cookware: Frying Pan]
- [Appliance: Stovetop]

## Nutrition
- [NutritionProfile: Carrot, Raw]
<Coverage, assumptions and estimates per serving>

## Steps

### Step 1 — <Action>

#### Ingredients
- [Vegetable: Carrot] — 300 g

#### Kitchen Tools
- [KitchenTool: Chef's Knife]
- [KitchenTool: Chopping Board]

#### Techniques
- [PreparationMethod: Slicing]

#### Safety Rules
- [FoodSafetyRule: Prevent Cross-Contamination]

#### Duration
<Duration>

#### Instructions
1. <Preparation instructions>

#### Completion Indicators
<Observable result>

#### Output
Sliced carrots

### Step 2 — <Action>

#### Inputs
- [Step 1: Sliced carrots] — all

#### Kitchen Tools
- [KitchenTool: Spatula]

#### Cookware
- [Cookware: Frying Pan]

#### Appliances
- [Appliance: Stovetop]

#### Techniques
- [CookingMethod: Pan Roasting]

#### Culinary Principles
- [CulinaryPrinciple: Moisture Management]

#### Heat
<Heat setting or temperature>

#### Duration
<Duration>

#### Instructions
1. <Detailed cooking instructions>

#### Completion Indicators
<Observable result>

#### Output
<Finished dish>

## Storage
<Handling and storage instructions>
```
