plugins {
    id("org.springframework.boot")
    kotlin("jvm")
    kotlin("plugin.spring")
}

dependencies {
    // 🔐 Explicit Spring Boot BOM (THIS IS THE KEY)
    implementation(platform("org.springframework.boot:spring-boot-dependencies:3.2.2"))

    implementation(project(":ledger-domain"))
    implementation(project(":ledger-application"))
    implementation(project(":ledger-infrastructure"))

    // Spring Boot starters (now versioned via BOM)
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Jackson (via BOM)
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

    // Coroutines (not managed by Boot)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
