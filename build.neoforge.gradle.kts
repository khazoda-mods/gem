import dev.kikugie.stonecutter.controller.task.StonecutterTaskMutexService

plugins {
  id("net.neoforged.moddev") version "2.0.151"
  id("me.modmuss50.mod-publish-plugin")
}

fun prop(name: String): String = sc.properties[name]

version = "${prop("mod.version")}+${sc.properties.getOrNull("mod.mc_label") ?: sc.current.version}"
base.archivesName = "${prop("mod.id")}-neoforge"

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
  implementation("com.khazoda:khazodacore-neoforge:${prop("deps.khazodacore")}+${sc.current.version}")
}

sourceSets.main {
  resources.srcDir(rootProject.file("src/generated/${sc.current.version}"))
  resources.exclude(".cache/**")
}

neoForge {
  version = prop("deps.neo_loader")

  mods {
    register(prop("mod.id")) {
      sourceSet(sourceSets.main.get())
    }
  }

  runs {
    configureEach {
      gameDirectory = rootProject.file("run/neoforge/${sc.current.version}")
    }

    register("client") {
      ideName = "NeoForge Client - ${sc.current.version}"
      client()
      taskBefore(tasks.named("prepareClientRun"))
    }

    register("server") {
      ideName = "NeoForge Server - ${sc.current.version}"
      server()
      taskBefore(tasks.named("prepareServerRun"))
    }
  }
}

tasks.processResources {
  val modFields = listOf(
    "id", "name", "version", "description",
    "authors", "license", "homepage", "issues",
    "icon", "banner", "background", "mixins"
  )
  val props = modFields.associateWith { prop("mod.$it") } + mapOf(
    "java" to requiredJava,
    "neoforge_minecraft" to prop("mod.neo_minecraft_compat"),
    "neoforge" to prop("mod.neo_compat"),
    "khazodacore" to prop("deps.khazodacore")
  )
  inputs.properties(props)
  filesMatching(listOf("META-INF/neoforge.mods.toml", "*.mixins.json")) { expand(props) }
  exclude("fabric.mod.json")
}

tasks.named("createMinecraftArtifacts") {
  dependsOn("stonecutterGenerate")
  usesService(StonecutterTaskMutexService.create(gradle, name))
}
