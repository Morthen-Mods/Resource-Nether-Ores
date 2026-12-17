import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader") version "0.3.0"

    id("net.fabricmc.fabric-loom") version "1.19.3" apply false
    id("net.minecraftforge.gradle") version "7.0.40" apply false
    id("net.neoforged.moddev") version "2.0.148" apply false
}

subprojects {
    repositories {
        // Older releases of Resource Library and Resource Config API
        maven("https://raw.githubusercontent.com/Stein-N/resources/main/maven")
    }
}

// Shared settings for every subproject. Mod info and loader versions are read from gradle.properties.
multiloaderSettings {
    applyMetadataReplacements(
        listOf("pack.mcmeta", "*.mixins.json", "fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml"),
        mapOf(
            "mod_credits" to providers.gradleProperty("mod_credits"),
            "minecraft_version_range" to providers.gradleProperty("minecraft_version_range"),
            "fabric_api_version" to fabricApiVersion,
            "fabric_loader_version" to fabricLoaderVersion,
            "forge_version" to forgeVersion,
            "forge_version_range" to providers.gradleProperty("forge_version_range"),
            "neoforge_version" to neoforgeVersion,
            "neoforge_loader_version" to providers.gradleProperty("neoforge_loader_version"),
            "resource_config_api" to providers.gradleProperty("resource_config_api"),
            "resource_library" to providers.gradleProperty("resource_library")
        )
    )

    runs {
        register("client") {
            client()
            programArgs("--username", "Dev")
            loadedMods.add(modId)
        }

        // Every loader generates its own data into <loader>/src/generated
        register("datagen") {
            onlyOn(Loader.FABRIC)
            clientData {
                outputDirectory = layout.projectDirectory.dir("fabric/src/generated")
            }
            runDirectory("data")
        }
        register("data") {
            onlyOn(Loader.NEOFORGE)
            clientData {
                outputDirectory = layout.projectDirectory.dir("neoforge/src/generated")
                existingResources.from(layout.projectDirectory.dir("common/src/main/resources"))
            }
            loadedMods.add(modId)
        }
        register("forgeData") {
            onlyOn(Loader.FORGE)
            clientData {
                outputDirectory = layout.projectDirectory.dir("forge/src/generated")
                existingResources.from(layout.projectDirectory.dir("common/src/main/resources"))
            }
            displayName("Data")
            runDirectory("data")
        }
    }

    // Uploads to CurseForge (curseforge_id) and Modrinth (modrinth_id)
    withModPublish {
        dependencies {
            requires("resource-library")
            fabric {
                requires("fabric-api")
            }
        }
    }
}
