rootProject.name = "DiscordStatusBot"

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)

    repositories {
        mavenCentral()
        gradlePluginPortal()

        maven {
            name = "papermc"
            url = uri("https://repo.papermc.io/repository/maven-public/")
        }
    }
}

include(
    "discord-api",
    "discord-paper-api",
    "discord-paper-legacy",
    "discord-paper-1_17_1_20",
    "discord-paper-1_20_5_1_21",
    "discord-paper-26_plus",
    "discord-velocity",
)

includeBuild("build-logic")