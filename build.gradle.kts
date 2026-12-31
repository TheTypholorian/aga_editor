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
    api("net.typho:maven_util:1.5.2")
    api("net.typho:standard_util:1.2.3")
    api("net.typho:compilation_util:1.0.0")
    api("net.typho:gui_util:1.0.0")
}

kotlin {
    jvmToolchain(21)
}