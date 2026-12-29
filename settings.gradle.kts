pluginManagement {
  repositories {
    mavenCentral()
    gradlePluginPortal()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.neoforged.net/releases/")
    maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
  }
}

plugins {
  id("dev.kikugie.stonecutter") version "0.10"
}

stonecutter {
  create(rootProject) {
    for (version in listOf("26.1", "26.2", "26.3", "26.4")) {
      for (loader in listOf("fabric", "neoforge")) {
        version("$version-$loader", version).buildscript("build.$loader.gradle.kts")
      }
    }
    vcsVersion = "26.1-fabric"
  }
}

rootProject.name = "gem"
