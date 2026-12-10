pluginManagement {
    repositories {
        google()
        // Google's mirror of Maven Central first: Central rate-limits (HTTP 429)
        // shared CI runner IPs. mavenCentral() stays as the fallback.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // Google's mirror of Maven Central first: Central rate-limits (HTTP 429)
        // shared CI runner IPs. mavenCentral() stays as the fallback.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
    }
}

rootProject.name = "email-android-mobile-app"
include(":app")
include(":wear")
