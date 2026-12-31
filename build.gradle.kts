plugins {
    kotlin("jvm") version "2.4.21"
}

group = "com.onionloop"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.snakeyaml:snakeyaml-engine:3.0.1")
    implementation("com.google.code.gson:gson:2.11.0")
}

kotlin {
    jvmToolchain(17)
}

fun catalogTask(taskName: String, summary: String, vararg optionKeys: String) {
    tasks.register<JavaExec>(taskName) {
        group = "catalog"
        description = summary
        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("com.onionloop.cli.MainKt")
        args(taskName)
        optionKeys.forEach { key ->
            providers.gradleProperty(key).orNull?.let { args("$key=$it") }
        }
    }
}

catalogTask("getInventory", "List compact catalog inventory and preferences.", "profile")
catalogTask("getRecipeContext", "Batch lookup for recipe planning.", "ingredients", "equipment", "methods",
    "principles", "safety", "fields", "profile")
catalogTask("compileRecipe", "Compile and validate recipe YAML.", "file", "out", "equipment", "strictEquipment", "profile")
catalogTask("listCatalogs", "List catalog commands and reference types.")
catalogTask("checkCatalogs", "Validate catalog entries and command registration.")
catalogTask("checkRecipe", "Validate recipe Markdown at -Pfile.", "file", "equipment", "strictEquipment", "profile")
file("src/main/resources/catalogs.txt").readLines().forEach { line ->
    val (kind, plural) = line.split(" ")
    catalogTask("list$plural", "List $plural by canonical name.")
    catalogTask("show$kind", "Show $kind by -Pname, optionally -Pfield or -Pfields.", "name", "field", "fields")
}

val cookingOptions = arrayOf("format", "profile", "maxActiveMinutes", "maxElapsedMinutes",
    "maxIngredients", "maxCookingVessels", "maxPrepMinutes", "strictEquipment", "maxEffort", "exclude", "limit")
catalogTask("getCookingContext", "Plan a dish from culinary functions and effort limits.",
    "ingredients", "equipment", "functions", "methods", "benefits",
    "decision", "priorities", "file", "step", *cookingOptions)
catalogTask("findIngredients", "Discover full and partial culinary function matches.", "functions", *cookingOptions)
catalogTask("findMethods", "Find techniques by benefit and available equipment.", "benefits", "equipment", *cookingOptions)
catalogTask("findEquipment", "Find equipment alternatives by capability.", "method", "format")
catalogTask("checkKnowledge", "Check planning knowledge against the catalogs.", "format")
for (task in listOf("evaluateRecipe", "evaluateEffort", "evaluateNutrition", "suggestSimplifications", "compareRecipes")) {
    catalogTask(task, "Optional recipe analysis.", "file", "files", "equipment", *cookingOptions)
}
