plugins {
  id("net.fabricmc.fabric-loom") version "1.20.2"
  id("me.modmuss50.mod-publish-plugin")
}

fun prop(name: String): String = sc.properties[name]

version = "${prop("mod.version")}+${sc.properties.getOrNull("mod.mc_label") ?: sc.current.version}"
base.archivesName = "${prop("mod.id")}-fabric"

val requiredJava = prop("deps.java").toInt()
java {
  withSourcesJar()
  toolchain.languageVersion = JavaLanguageVersion.of(requiredJava)
}
tasks.withType<JavaCompile>().configureEach {
  options.release = requiredJava
}

repositories {
  maven("https://maven.khazoda.com/releases") {
    content { includeGroup("com.khazoda") }
  }
}

dependencies {
  minecraft("com.mojang:minecraft:${sc.current.version}")
  implementation("net.fabricmc:fabric-loader:${prop("deps.fabric_loader")}")
  implementation("net.fabricmc.fabric-api:fabric-api:${prop("deps.fabric_api")}")
  implementation("com.khazoda:khazodacore-fabric:${prop("deps.khazodacore")}+${sc.current.version}")
}

fabricApi {
  configureDataGeneration {
    client.set(true)
    modId.set(prop("mod.id"))
    outputDirectory.set(rootProject.file("src/generated/${sc.current.version}"))
  }
}

sourceSets.main {
  resources.exclude(".cache/**")
}

loom {
  fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")

  runs.configureEach {
    displayName.set("Fabric ${name.replaceFirstChar(Char::uppercase)} - ${sc.current.version}")
    appendProjectPathToDisplayName.set(false)
    generateRunConfig = name != "datagen"
    preferGradleTask = true
    runDirectory = rootProject.file("run/fabric/${sc.current.version}")
  }
}

tasks.processResources {
  val modFields = listOf(
    "id", "name", "version", "description",
    "authors", "license", "homepage", "sources",
    "issues", "discord", "icon", "banner", "background", "mixins"
  )
  val props = modFields.associateWith { prop("mod.$it") } + mapOf(
    "fabric_minecraft" to prop("mod.fabric_compat"),
    "fabric_loader" to prop("deps.fabric_loader"),
    "khazodacore" to prop("deps.khazodacore"),
    "java" to requiredJava
  )
  inputs.properties(props)
  filesMatching(listOf("fabric.mod.json", "*.mixins.json")) { expand(props) }
  exclude("META-INF/neoforge.mods.toml")
}
