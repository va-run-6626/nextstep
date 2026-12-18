 plugins{
    java
    id("com.diffplug.spotless") version "8.12.0"
 }
 java {
    toolchain{
        languageVersion = JavaLanguageVersion.of(25)
    }
 }
 spotless {
    java {
        googleJavaFormat()
    }
}
repositories {
    mavenCentral()
}