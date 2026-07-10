plugins {
    id("java")
    id("io.freefair.lombok") version "8.4"
}

group = "org.powernukkitx.updatenotifier"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://repo.powernukkitx.org/releases")
    maven("https://jitpack.io")
    maven("https://repo.opencollab.dev/maven-releases")
    maven("https://repo.opencollab.dev/maven-snapshots")
}

dependencies {
    compileOnly("org.powernukkitx:server:nightly-SNAPSHOT")
}

tasks.jar {
    archiveFileName.set("UpdateNotifier.jar")
}