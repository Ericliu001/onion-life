# Onion Life

An offline Kotlin catalog for agents creating recipes. Use [the recipe workflow](workflows/recipe/create-recipe.md)
and [the Markdown template](workflows/recipe/template.md). A [complete example](recipes/cumin-carrots/recipe.md)
shows how to pass ingredients from one step to another.

## Commands

Use JDK 17 and the Gradle wrapper from the repository root. The initial build needs access to
Gradle and Maven dependencies unless already cached. Catalog lookups use local data only.
Add `--offline` when working from cached dependencies. Use `-q` for plain text output.

```sh
./gradlew -q listCatalogs
./gradlew -q listVegetables
./gradlew -q showVegetable -Pname=Carrot
./gradlew -q showSpice -Pname="Ground Cumin" -Pfield=typicalQuantity
./gradlew -q showCookingMethod -Pname="Pan Roasting" -Pfields=procedure,completionIndicators
./gradlew -q showNutritionProfile -Pname="Carrot, Raw"
./gradlew -q checkCatalogs
./gradlew -q checkRecipe -Pfile=recipes/cumin-carrots/recipe.md
./gradlew test
```

Each row of `listCatalogs` gives the reference type, list command and show command.
Names and fields are case-sensitive. Use canonical names even when an entry includes aliases.
A single field returns its value. Multiple fields are labelled in request order. Invalid lookups
and failed validation exit non-zero.

## Scope

The 32 starter catalogs contain representative examples. Availability in a catalog says nothing
about suitability, stock at a particular store, or compatibility. Nutrition profiles are independent,
state-specific records. Unknown values are not zero. The initial nutrition and safety coverage
is limited. Never infer that an absent hazard is safe or report a partial nutrient sum as a meal total.

## Extending the catalog

- Define a value in its own Kotlin file under `src/main/kotlin/com/onionloop/catalog/`.
  Register it in the corresponding catalog's ordered list. Keep names unique within that catalog.
- Use the ten models in `model/`. Ingredient categories share Ingredient and method categories share
  Technique. Keep relationships and quantities in recipes. Do not add links between catalog entries.
- For a new catalog, add its object to Registry and its singular and plural tokens to
  `src/main/resources/catalogs.txt` in the same order. Gradle registers both commands from that file.
- Include sources for nutrition and safety data. Record the food state, reference mass and units
  for each micronutrient. Check the jurisdiction and review date of safety advice.
- Run the tests and both check commands above. The checker validates the documented Markdown subset,
  reference types, prior outputs, equipment sets and ingredient totals. It cannot interpret prose,
  establish safety or verify culinary decisions.
