plugins {
    java
    id("java-common")
}

dependencies {
    implementation(project(":discord-api"))

    compileOnly(libs.lamp.bukkit)
}