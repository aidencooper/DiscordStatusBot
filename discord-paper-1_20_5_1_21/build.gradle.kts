plugins {
    id("java-common")
    id("paper-1_20_5_1_21")
}

dependencies {
    implementation(project(":discord-api"))
    implementation(project(":discord-paper-api"))

    compileOnly(libs.paper.v1205121)
}