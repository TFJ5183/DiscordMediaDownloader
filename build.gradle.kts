group = "dev.thekoi"
version = "1.0-SNAPSHOT"

// Repositories
repositories {
    mavenCentral()
}

// Plugins
plugins {
    id("java")
}

// Dependencies
dependencies {
    implementation("net.dv8tion:JDA:6.5.0")
    implementation("ch.qos.logback:logback-classic:1.5.6")
    implementation("io.github.cdimascio:dotenv-java:3.2.0")
}
