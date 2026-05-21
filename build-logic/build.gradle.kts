plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
}

gradlePlugin {
    plugins {
        create("javaCommon") {
            id = "java-common"
            implementationClass = "net.aidencooper.discordstatusbot.JavaCommonPlugin"
        }

        create("paperLegacy") {
            id = "paper-legacy"
            implementationClass = "net.aidencooper.discordstatusbot.PaperLegacyPlugin"
        }

        create("paper1_17_1_20") {
            id = "paper-1_17_1_20"
            implementationClass = "net.aidencooper.discordstatusbot.Paper1_17_1_20Plugin"
        }

        create("paper1_20_5_1_21") {
            id = "paper-1_20_5_1_21"
            implementationClass = "net.aidencooper.discordstatusbot.Paper1_20_5_1_21Plugin"
        }

        create("paper26_plus") {
            id = "paper-26_plus"
            implementationClass = "net.aidencooper.discordstatusbot.Paper26_PlusPlugin"
        }

        create("velocity") {
            id = "velocity"
            implementationClass = "net.aidencooper.discordstatusbot.VelocityPlugin"
        }
    }
}