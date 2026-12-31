package com.onionloop

import com.google.gson.JsonParser
import com.onionloop.cli.command
import com.onionloop.recipe.*
import java.io.File
import kotlin.test.*

class CookingTest {
    private val example = "recipes/tomato-egg-rice/recipe.yaml"
    private val salad = "src/test/resources/recipes/apple-cucumber.yaml"
    private val profile = "workflows/recipe/preferences.example.yaml"
    private fun run(task: String, vararg args: Pair<String, String>) = JsonParser.parseString(
        command(task, mapOf("format" to "json", "profile" to profile, "file" to example) + args)
    ).asJsonObject

    @Test fun registeredKnowledgeAndCommands() {
        assertEquals("OK", run("checkKnowledge")["status"].asString)
        assertContains(run("findEquipment", "method" to "Stir Frying")["PAN"].toString(), "Wok")
        val methods = run("findMethods", "benefits" to "AROMATIC_DEPTH",
            "equipment" to "Frying Pan", "maxEffort" to "LOW")["methods"].asJsonArray
        assertEquals(1, methods.size())
        assertContains(methods.single().toString(), "Sautéing")
        assertContains(methods.single().toString(), "Stovetop")
    }

    @Test fun fullAndPartialMatchesWithExclusions() {
        val options = arrayOf("functions" to "acidity,crunch,freshness", "maxPrepMinutes" to "1")
        val rows = run("findIngredients", *options)["alternatives"].asJsonArray
        assertContains(rows.first().toString(), "Apple")
        assertEquals(3, rows.first().asJsonObject["matches"].asJsonArray.size())
        assertTrue(rows.any { it.asJsonObject["matches"].asJsonArray.size() == 1 })
        assertTrue(rows.all { it.asJsonObject["prepMinutes"].asInt <= 1 })
        assertFalse("[Fruit: Apple]" in run("findIngredients", *options, "exclude" to "Apple").toString())
    }

    @Test fun contextRespectsLimitsAndAliases() {
        val context = run("getCookingContext", "ingredients" to "Egg,Rice", "maxIngredients" to "2",
            "maxCookingVessels" to "0")
        assertContains(context["selected"].toString(), "Chicken Egg")
        assertContains(context["selected"].toString(), "White Rice, Cooked")
        assertEquals(0, context["alternatives"].asJsonArray.size())
        assertFalse("CookingMethod" in context["methods"].toString())
        assertTrue(context.has("simplify"))
        assertTrue(run("getCookingContext")["alternatives"].asJsonArray.size() > 0)
    }

    @Test fun optionalReviewAndComparison() {
        val report = run("evaluateRecipe", "maxElapsedMinutes" to "10")
        val effort = report["effort"].asJsonObject
        assertEquals(13, effort["elapsedMinutes"].asInt)
        assertTrue(effort["activeMinutes"].isJsonNull)
        assertContains(effort.toString(), "exceeds 10")
        assertEquals(1, effort["cookingVesselCount"].asInt)
        assertEquals(465.21, report["nutrition"].asJsonObject["perServing"].asJsonObject["Energy (kcal)"].asDouble)
        assertContains(run("suggestSimplifications").toString(), "Tomato")
        assertEquals(2, run("compareRecipes", "files" to "$example,$salad")["recipes"].asJsonArray.size())
    }

    @Test fun statedDurationsAndProfileOverrides() {
        val file = File.createTempFile("recipe", ".yaml")
        val settings = File.createTempFile("preferences", ".yaml")
        try {
            file.writeText(File(example).readText().replace("    minutes:", "    activeMinutes: 1\n    minutes:"))
            settings.writeText("constraints: {maxActiveMinutes: 2}\ntargets: {minimumFibreGrams: 6}")
            val options = arrayOf("profile" to settings.path, "file" to file.path)
            val result = run("evaluateEffort", *options, "maxActiveMinutes" to "4")["effort"].asJsonObject
            assertEquals(4, result["activeMinutes"].asInt)
            assertEquals(9, result["passiveMinutes"].asInt)
            assertContains(result["constraints"].toString(), "within 4")
            assertContains(run("evaluateNutrition", *options).toString(), "below 6")
            file.writeText(file.readText().replace("activeMinutes: 1", "activeMinutes: 42"))
            assertFailsWith<IllegalArgumentException> { run("evaluateEffort", *options) }
        } finally {
            file.delete()
            settings.delete()
        }
    }

    @Test fun unambiguousStateOrUnknown() {
        val yaml = readYaml(File(example)) - "profiles"
        val missing = parsePlan(yaml).calculateNutrition()
        assertTrue(missing.perServing.values.all { it == null })
        val resolved = parsePlan(yaml + ("states" to mapOf("Rice" to "Cooked")))
        assertEquals("White Rice, Cooked", resolved.profiles.values.single())
        assertFailsWith<IllegalArgumentException> { parsePlan(yaml + ("states" to mapOf("Rice" to "Raw"))) }
    }

    @Test fun unconventionalCombinationAndSeasoningOverlap() {
        val context = run("getCookingContext", "ingredients" to "Salt,Soy Sauce")
        assertContains(context["simplify"].toString(), "share SALTINESS")
        val report = run("evaluateRecipe", "file" to salad)
        assertContains(report["suggestions"].toString(), "share SALTINESS")
        assertTrue(report["nutrition"].asJsonObject["perServing"].asJsonObject["Energy (kcal)"].isJsonNull)
        assertContains(command("compileRecipe", mapOf("file" to salad)), "Dressed strips")
    }

    @Test fun conflictingParallelSteps() {
        val file = File.createTempFile("conflict", ".yaml")
        try {
            file.writeText(File(example).readText()
                .replace("minutes: 3", "minutes: 3\n    activeMinutes: 3")
                .replace("minutes: 4", "minutes: 4\n    activeMinutes: 4\n    startMinute: 0")
                .replace("Chopping Board]", "Chopping Board, Frying Pan]"))
            val effort = run("evaluateEffort", "file" to file.path)["effort"].asJsonObject
            assertContains(effort["warnings"].toString(), "Frying Pan")
            assertContains(effort["warnings"].toString(), "simultaneous attention")
        } finally {
            file.delete()
        }
    }

    @Test fun legacySubstitutionsExplainRoles() {
        val result = command("getRecipeContext", mapOf("ingredients" to "White Rice",
            "fields" to "substitutions", "profile" to profile))
        assertContains(result, "CARBOHYDRATE")
        assertContains(result, "Jasmine Rice")
    }

    @Test fun invalidQueriesFail() {
        for (arg in listOf("functions" to "UNKNOWN", "limit" to "-1", "ingredients" to "Missing",
            "maxActiveMinutes" to "-1", "maxEffort" to "unknown", "format" to "xml")) {
            assertFailsWith<IllegalArgumentException> { run("getCookingContext", arg) }
        }
        assertFailsWith<IllegalArgumentException> { run("getCookingContext", "ingredients" to "Egg", "exclude" to "Chicken Egg") }
    }
}
