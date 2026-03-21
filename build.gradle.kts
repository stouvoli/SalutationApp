plugins {
    id("java")
    application
    // Plugin officiel pour automatiser la configuration de JavaFX
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "ci.pigier"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

javafx {
    // Version alignée sur le JDK 24
    version = "21"
    // Modules de base pour les interfaces et le FXML
    modules("javafx.controls", "javafx.fxml")
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.testfx:testfx-core:4.0.16-alpha")
    testImplementation("org.testfx:testfx-junit5:4.0.16-alpha")
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaExec> {
    // Autorise explicitement JavaFX à accéder aux fonctions natives du système
    jvmArgs("--enable-native-access=javafx.graphics")
}
