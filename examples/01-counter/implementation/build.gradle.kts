plugins {
    kotlin("jvm") version "2.1.21"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("io.kotest:kotest-runner-junit5:5.9.1")
    testImplementation("io.kotest:kotest-assertions-core:5.9.1")
    testImplementation("io.kotest:kotest-property:5.9.1")
    testImplementation("net.jqwik:jqwik:1.9.3")
    testImplementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
}

kotlin {
    jvmToolchain(21)
}

val repoDir = layout.projectDirectory.dir("../../..")
val traceDir = layout.projectDirectory.dir("../traces")
val generateTraces by tasks.registering(Exec::class) {
    workingDir(repoDir.asFile)
    commandLine("bash", "scripts/generate-counter-traces.sh")
}

tasks.test {
    useJUnitPlatform()
    dependsOn(generateTraces)
    systemProperty("traceDir", traceDir.asFile.absolutePath)
    inputs.dir(traceDir)
}
