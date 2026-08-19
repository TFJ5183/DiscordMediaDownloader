group = "dev.thekoi"
version = "1.0"

// Repositories
repositories {
    mavenCentral()
}

// Plugins
plugins {
    id("java")
    id("com.gradleup.shadow") version "9.0.0"
}

// Dependencies
dependencies {
    implementation("net.dv8tion:JDA:6.5.0")
    implementation("ch.qos.logback:logback-classic:1.6.3")
    implementation("io.github.cdimascio:dotenv-java:3.2.0")
}

// Tasks
tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "dev.thekoi.Main"
        )
    }
}