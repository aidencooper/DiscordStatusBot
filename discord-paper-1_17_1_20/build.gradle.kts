plugins {
    id("java-common")
    id("paper-1_17_1_20")
}

dependencies {
    implementation(project(":discord-api"))
    implementation(project(":discord-paper-api"))

    compileOnly(libs.paper.v117120)
}