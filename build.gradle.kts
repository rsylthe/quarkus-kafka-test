group = "org.acme"
version = "1.0.0-SNAPSHOT"

val quarkusVersion: String by project

plugins {
  id("io.quarkus")
  kotlin("jvm") version "2.3.10"
  kotlin("plugin.allopen") version "2.3.10"
}

repositories {
  mavenCentral()
  mavenLocal()
}

dependencies {
  implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:${quarkusVersion}"))
  implementation("io.quarkus:quarkus-kotlin")
  implementation("io.quarkus:quarkus-messaging-kafka")
  implementation("io.quarkus:quarkus-arc")
  implementation("io.github.oshai:kotlin-logging-jvm:7.0.14")

  testImplementation("io.quarkus:quarkus-junit5")
}

kotlin {
  jvmToolchain(jdkVersion = 21)
}

allOpen {
  annotation("jakarta.ws.rs.Path")
  annotation("jakarta.enterprise.context.ApplicationScoped")
  annotation("jakarta.persistence.Entity")
  annotation("io.quarkus.test.junit.QuarkusTest")
}

tasks.withType<Test> {
  systemProperty("java.util.logging.manager", "org.jboss.logmanager.LogManager")
}
