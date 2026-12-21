pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.architectury.dev")
        maven("https://maven.minecraftforge.net")
        maven("https://maven.neoforged.net/releases/")
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.kikugie.dev/snapshots")
        maven("https://maven.terraformersmc.com/")
        maven("https://maven.shedaniel.me/")
        maven("https://maven.meza.gg/snapshots")
    }
}

plugins {
    id("gg.meza.stonecraft") version "1.15.11"
    id("dev.kikugie.stonecutter") version "0.10.1"
}

stonecutter {
    centralScript = "build.gradle.kts"
    kotlinController = true
    shared {
        fun mc(
            version: String,
            vararg loaders: String,
        ) {
            for (it in loaders) version("$version-$it", version)
        }

        mc("1.21", "fabric", "neoforge")
        mc("1.21.4", "fabric", "neoforge")
        mc("1.21.5", "fabric", "neoforge")
        mc("1.21.6", "fabric", "neoforge")
        mc("1.21.9", "fabric", "neoforge")
        mc("1.21.11", "fabric", "neoforge")
        mc("26.1", "fabric", "neoforge")
        mc("26.2", "fabric", "neoforge")
        mc("26.3", "fabric", "neoforge")
        mc("26.4", "fabric", "neoforge")

        vcsVersion = "26.4-fabric"
    }
    create(rootProject)
}

rootProject.name = "SoundsBeGone"
