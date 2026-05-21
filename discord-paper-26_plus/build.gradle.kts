plugins {
    id("java-common")
    id("paper-26_plus")
}

dependencies {
    implementation(project(":discord-api"))
    implementation(project(":discord-paper-api"))

    compileOnly(libs.paper.v26plus)
}