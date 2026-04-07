plugins {
    `maven-publish`
    kotlin("jvm") version "2.3.10"
    kotlin("plugin.serialization") version "2.3.10"
}

group = "dev.thoq.conduit"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            groupId = project.group.toString()
            artifactId = "conduit"
            version = project.version.toString()
        }
    }
}

tasks.test {
    useJUnitPlatform()
}

java {
    withSourcesJar()
}
