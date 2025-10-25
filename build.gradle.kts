plugins {
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.serialization") version "1.9.24"
    id("io.qameta.allure") version "2.12.0"
    jacoco
}

repositories {
    mavenCentral()
}

dependencies {
    // Ktor Client
    val ktor = "2.3.11"
    implementation("io.ktor:ktor-client-core:$ktor")
    implementation("io.ktor:ktor-client-cio:$ktor")
    implementation("io.ktor:ktor-client-content-negotiation:$ktor")
    implementation("io.ktor:ktor-serialization-kotlinx-json:$ktor")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")

    // Test
    testImplementation(kotlin("test"))
    testImplementation("io.ktor:ktor-client-mock:$ktor")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
    testImplementation("io.qameta.allure:allure-junit5:2.29.0")
}

tasks.test {
    useJUnitPlatform()
    systemProperty("junit.jupiter.extensions.autodetection.enabled", "true")
    finalizedBy("allureReport")
}

kotlin {
    jvmToolchain(17)
}

allure {
    adapter {
        autoconfigure.set(true)
        frameworks {
            junit5 {
                enabled.set(true)
            }
        }
    }
    report {
        version.set("2.29.0")
    }
}

jacoco {
    toolVersion = "0.8.12"
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
    }
}


