plugins {
    kotlin("jvm")
    kotlin("plugin.spring")
}

dependencies {
    implementation(project(":ledger-domain"))
    implementation(project(":ledger-application"))

    // Spring Framework (explicit versions – REQUIRED)
    implementation("org.springframework:spring-context:6.1.3")
    implementation("org.springframework:spring-web:6.1.3")

    // Jackson
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.16.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // Testing
    testImplementation("org.springframework:spring-test:6.1.3")
    testImplementation(kotlin("test"))
}
