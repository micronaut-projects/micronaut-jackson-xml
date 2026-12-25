plugins {
    id("io.micronaut.build.internal.jackson-xml-examples")
    id("java-library")
    id("io.micronaut.build.internal.java-base")
    id("io.micronaut.build.internal.typescript")
}

dependencies {
    // The Java models in src/test/java are processed by javac
    testAnnotationProcessor(platform(mn.micronaut.core.bom))
    testAnnotationProcessor(mn.micronaut.inject.java)
    testImplementation(platform(mn.micronaut.core.bom))
    testImplementation("io.micronaut:micronaut-context-typescript")
    testImplementation(mnTest.micronaut.test.junit5)
    testRuntimeOnly(mnTest.junit.jupiter.engine)
    testImplementation(mn.micronaut.http.client)
    testImplementation(mn.micronaut.http.server.netty)
    testImplementation(projects.micronautJacksonXml)
    testRuntimeOnly(mnLogging.logback.classic)
    testRuntimeOnly(mnTest.junit.platform.launcher)
}

tasks.withType<Test> {
    useJUnitPlatform()
}
