plugins {
    kotlin("jvm") version "2.4.21"
}

group = "net.typho"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://typho.net/maven")
    maven("https://www.jetbrains.com/intellij-repository/releases")
    maven("https://cache-redirector.jetbrains.com/intellij-dependencies")
}

dependencies {
    implementation("com.formdev:flatlaf:3.8")
    implementation("net.typho:maven_util:1.5.2")
    implementation("net.typho:parsing_util:2.0.3")
    implementation("net.typho:compilation_util:1.0.0")
    implementation("net.typho:gui_util:1.0.0")
}

kotlin {
    jvmToolchain(21)
}