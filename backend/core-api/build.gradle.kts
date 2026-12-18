 plugins{
    java
    id("org.springframework.boot") version "4.2.1"
    id("io.spring.dependency-management") version "1.1.7"
    id("com.diffplug.spotless") version "8.12.0"
 }
dependencies{
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-resttestclient")
}
 java {
    toolchain{
        languageVersion = JavaLanguageVersion.of(25)
    }
 }
 spotless {
    java {
        palantirJavaFormat()
    }
}
repositories {
    mavenCentral()
}
tasks.withType<Test> {
    useJUnitPlatform()
}
