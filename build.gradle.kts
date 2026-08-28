plugins {
    id("java-library")
    idea
    id("com.gradleup.shadow") version "9.4.1"
    id("com.diffplug.spotless") version "8.4.0"
}

val pluginGroup: String by extra
val pluginVersion: String by extra

group = pluginGroup
version = pluginVersion

val acfVersion = "0.5.1-SNAPSHOT"
val paperVersion = "1.20.4-R0.1-SNAPSHOT"
val votifierVersion = "nuvotifier-2.7.3"
val luckpermsVersion = "5.4"

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

repositories {
    mavenCentral()
    flatDir { dirs("libraries") } // NuVotifier
    maven("https://repo.papermc.io/repository/maven-public/") // Paper
    maven("https://repo.aikar.co/content/groups/aikar/") // ACF
}

dependencies {
    implementation("co.aikar:acf-paper:$acfVersion")
    compileOnly("io.papermc.paper:paper-api:$paperVersion")
    compileOnly(":$votifierVersion") // https://github.com/NuVotifier/NuVotifier/issues/237
    compileOnly("net.luckperms:api:$luckpermsVersion")
}

spotless {
    java {
        endWithNewline()
        removeUnusedImports()
        trimTrailingWhitespace()
        leadingTabsToSpaces(4)
    }

    kotlinGradle {
        endWithNewline()
        leadingTabsToSpaces(4)
        trimTrailingWhitespace()
    }
}

tasks {
    shadowJar {
        relocate("co.aikar.commands", "de.stealwonders.epicsuite.libs.acf")
        relocate("co.aikar.locales", "de.stealwonders.epicsuite.libs.locales")
    }

    build {
        dependsOn(spotlessApply)
        dependsOn(shadowJar)
    }

    processResources {
        val props = mapOf("version" to pluginVersion)
        inputs.properties(props)
        filesMatching("plugin.yml") {
            expand(props)
        }
    }

    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = 17
    }
}

// IDEA no longer automatically downloads sources/javadoc jars for dependencies, so we need to explicitly enable the behavior.
idea {
    module {
        isDownloadSources = true
        isDownloadJavadoc = true
    }
}
