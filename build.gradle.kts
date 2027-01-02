plugins {
    kotlin("jvm") version "2.4.21"
}

group = "com.onionloop"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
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

catalogTask("getInventory", "List names grouped by catalog.", "format")
catalogTask("compileRecipe", "Compile and validate recipe JSON.", "file", "out", "equipment", "strictEquipment")
catalogTask("checkRecipe", "Validate recipe Markdown.", "file", "equipment", "strictEquipment")
catalogTask("listWorkflows", "List workflows, optionally filtered by -Pquery.", "query", "format")
catalogTask("showWorkflow", "Read workflow Markdown by -Pname.", "name", "format")
catalogTask("listCatalogs", "List catalogs and groups.", "format")
catalogTask("checkCatalogs", "Validate catalog entries and command registration.")
catalogTask("checkKnowledge", "Validate relationships and catalog coverage.", "format")
catalogTask("describeCatalog", "List fields and outgoing relationships.", "catalog", "format")
catalogTask("listRelationships", "List source, field and target catalogs.", "format")
catalogTask("query", "Read matching records.", "catalog", "name", "names", "where", "fields", "market", "format")
catalogTask("related", "Follow a named relationship.", "catalog", "name", "relation", "fields", "format")
file("src/main/resources/catalogs.txt").readLines().forEach { line ->
    val (kind, plural) = line.split(" ")
    catalogTask("list$plural", "List $plural by canonical name.", "format")
    catalogTask("show$kind", "Show $kind by -Pname.", "name", "field", "fields", "format")
}

catalogTask("describeTransformation", "Match ingredient properties with a method.", "ingredient", "method", "format")
catalogTask("renderRecipe", "Render one view of a validated recipe.", "file", "view", "out", "equipment", "strictEquipment")
