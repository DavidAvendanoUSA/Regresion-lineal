plugins {
    kotlin("jvm") version "1.9.23"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("com.opencsv:opencsv:5.9")
}

application {
    mainClass.set("MainKt")
}
