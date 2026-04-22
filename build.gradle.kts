plugins {
    id("io.micronaut.application") version "4.4.4"
    id("gg.jte.gradle") version "3.2.3"
    id("application")
}

version = "0.1"
group = "com.example.usermini"

repositories {
    mavenCentral()
}

dependencies {
    annotationProcessor("io.micronaut:micronaut-inject-java")
    annotationProcessor("io.micronaut.validation:micronaut-validation-processor")
    annotationProcessor("io.micronaut.serde:micronaut-serde-processor")
    annotationProcessor("io.micronaut.data:micronaut-data-processor")

    implementation("io.micronaut:micronaut-runtime")
    implementation("io.micronaut:micronaut-http-server-netty")
    implementation("io.micronaut.views:micronaut-views-jte")
    implementation("io.micronaut.data:micronaut-data-jdbc")
    implementation("io.micronaut.flyway:micronaut-flyway")
    implementation("io.micronaut.sql:micronaut-jdbc-hikari")
    implementation("io.micronaut.validation:micronaut-validation")
    runtimeOnly("org.hibernate.validator:hibernate-validator:8.0.2.Final")
    implementation("jakarta.persistence:jakarta.persistence-api")
    implementation("io.micronaut.email:micronaut-email")
    implementation("io.micronaut.email:micronaut-email-javamail")
    implementation("io.micronaut.serde:micronaut-serde-jackson")
    implementation("gg.jte:jte:3.2.1")
    implementation("com.google.guava:guava:33.0.0-jre")
    implementation("ch.qos.logback:logback-classic:1.5.18")
    runtimeOnly("org.eclipse.angus:angus-mail:2.0.3")
    runtimeOnly("org.eclipse.angus:angus-activation:2.0.2")
    implementation("org.mindrot:jbcrypt:0.4")
    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")

    runtimeOnly("org.postgresql:postgresql")
    runtimeOnly("org.flywaydb:flyway-database-postgresql")
    runtimeOnly("org.yaml:snakeyaml")

    testImplementation("io.micronaut.test:micronaut-test-junit5")
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
    testImplementation("org.mockito:mockito-core:5.10.0")
    testImplementation("org.mockito:mockito-junit-jupiter")
}

application {
    mainClass = "com.example.usermini.Application"
}

micronaut {
    runtime("netty")
    testRuntime("junit5")
    processing {
        incremental(true)
        annotations("com.example.usermini.*")
    }
}

jte {
    sourceDirectory.set(project.file("src/main/resources/views").toPath())
    generate()
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
