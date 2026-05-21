plugins {
    id("java-common")
    id("velocity")
}

dependencies {
    implementation(project(":discord-api"))

    compileOnly(libs.velocity)

    compileOnly(libs.lamp.velocity)
}