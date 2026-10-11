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

val cloudVersion = "2.0.1" // cloud-paper
val cloudAnnotationsVersion = "2.1.0"
val paperVersion = "1.21.11-R0.1-SNAPSHOT"
val votifierVersion = "nuvotifier-2.7.3"
val luckpermsVersion = "5.5"
val essentialsVersion = "2.20.1"
val junitVersion = "6.1.3"

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

repositories {
    mavenCentral()
    flatDir { dirs("libraries") } // NuVotifier
    maven("https://repo.papermc.io/repository/maven-public/") // Paper
    maven("https://repo.essentialsx.net/releases/") // EssentialsX
}

dependencies {
    implementation("org.incendo:cloud-paper:$cloudVersion")
    implementation("org.incendo:cloud-annotations:$cloudAnnotationsVersion")
    compileOnly("io.papermc.paper:paper-api:$paperVersion")
    compileOnly(":$votifierVersion") // https://github.com/NuVotifier/NuVotifier/issues/237
    compileOnly("net.luckperms:api:$luckpermsVersion")
    compileOnly("net.essentialsx:EssentialsX:$essentialsVersion") { isTransitive = false } // Pulls in Bukkit and Adventure otherwise.

    testImplementation("io.papermc.paper:paper-api:$paperVersion")
    testImplementation(platform("org.junit:junit-bom:$junitVersion"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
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
        relocate("org.incendo.cloud", "com.epicquestz.epicsuite.libs.cloud")
        relocate("io.leangen.geantyref", "com.epicquestz.epicsuite.libs.geantyref")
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

    test {
        useJUnitPlatform()
    }

    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = 21
    }
}

// IDEA no longer automatically downloads sources/javadoc jars for dependencies, so we need to explicitly enable the behavior.
idea {
    module {
        isDownloadSources = true
        isDownloadJavadoc = true
    }
}
