dependencyResolutionManagement {
	@Suppress("UnstableApiUsage")
	repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
	@Suppress("UnstableApiUsage")
	repositories {
		mavenCentral()
		mavenLocal()
		maven { url = uri("https://europe-west1-maven.pkg.dev/taktik-icure/maven-icure") }
		maven { url = uri("https://europe-west1-maven.pkg.dev/taktik-icure/maven-icure-public") }
	}

	versionCatalogs {
		create("coreLibs") {
			from(files("../kraken-common/libs.versions.toml"))
		}
	}
}
