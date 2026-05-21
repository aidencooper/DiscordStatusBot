plugins {
    id("java-common")
    id("paper-legacy")
}

dependencies {
    implementation(project(":discord-api"))
    implementation(project(":discord-paper-api"))

    compileOnly(libs.paper.legacy)
}