package net.aidencooper.discordstatusbot

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.api.tasks.compile.JavaCompile

class VelocityPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.plugins.apply("java")

        project.extensions.configure(JavaPluginExtension::class.java) {
            toolchain.languageVersion.set(JavaLanguageVersion.of(21))
        }

        project.tasks.withType(JavaCompile::class.java).configureEach {
            options.release.set(21)
        }
    }
}