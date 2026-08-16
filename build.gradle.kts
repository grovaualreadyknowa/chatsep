import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("net.fabricmc.fabric-loom") version "1.17.17"
    kotlin("jvm") version "2.4.0"
    `maven-publish`
}

version = property("mod_version") as String
group = property("maven_group") as String

val minecraftVersion = project.property("minecraft_version") as String
val loaderVersion = project.property("loader_version") as String
val fabricKotlinVersion = project.property("fabric_kotlin_version") as String
val modMenuVersion = project.property("modmenu_version") as String
val modArchiveName = project.property("archives_base_name") as String

base {
    archivesName.set(modArchiveName)
}

repositories {
    mavenCentral()
    maven("https://maven.terraformersmc.com/releases") {
        name = "Terraformers"
    }
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    implementation("net.fabricmc:fabric-loader:$loaderVersion")
    implementation("net.fabricmc:fabric-language-kotlin:$fabricKotlinVersion")

    compileOnly("com.terraformersmc:modmenu:$modMenuVersion")
    runtimeOnly("com.terraformersmc:modmenu:$modMenuVersion")

    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.12.2")
}

tasks.processResources {
    inputs.property("version", project.version)
    inputs.property("minecraft_version", minecraftVersion)
    inputs.property("loader_version", loaderVersion)
    inputs.property("fabric_kotlin_version", fabricKotlinVersion)

    filesMatching("fabric.mod.json") {
        expand(
            "version" to project.version,
            "minecraft_version" to minecraftVersion,
            "loader_version" to loaderVersion,
            "fabric_kotlin_version" to fabricKotlinVersion
        )
    }
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(25)
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(JvmTarget.fromTarget("25"))
}

tasks.test {
    useJUnitPlatform()
}

tasks.jar {
    archiveFileName.set("$modArchiveName-${project.version}+$minecraftVersion.jar")
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
}
