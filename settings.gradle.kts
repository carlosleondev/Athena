rootProject.name = "Athena"

val subprojectNames = listOf("domain", "application", "infrastructure")
subprojectNames.forEach { includePrefixed(it) }

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

fun includePrefixed(name: String) {
	val kebabName = name.replace(":", "-")
	val path = name.replace(":", "/")
	val baseName = "${rootProject.name}-$kebabName"

	include(baseName)
	project(":$baseName").projectDir = file(path)
}