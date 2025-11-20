plugins {
	java
}

repositories {
	mavenCentral()
}

dependencies {
	implementation(projects.athenaDomain)
	implementation(libs.slf4j.api)
	compileOnly(libs.annotations)
}
