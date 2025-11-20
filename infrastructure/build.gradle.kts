plugins {
	java
	alias(libs.plugins.spring.boot)
	alias(libs.plugins.spring.depmg)
}

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation(projects.athenaDomain)
	implementation(projects.athenaApplication)

	implementation(libs.spring.starter.web)
	implementation(libs.spring.starter.security)
	implementation(libs.spring.starter.jpa)
	implementation(libs.jwt)
	implementation(libs.env)
	compileOnly(libs.annotations)
	runtimeOnly(libs.h2)

	testImplementation(libs.spring.starter.test)
	testImplementation(libs.spring.security.test)
	testRuntimeOnly(libs.junit.launcher)
}

tasks.withType<Test> {
	useJUnitPlatform()
}
