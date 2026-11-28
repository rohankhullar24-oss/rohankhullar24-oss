pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "sms-sorter"
include(":core")
// The Android module needs the Android SDK. Skip it with -PcoreOnly to run
// just the pure-Kotlin parser tests on a machine without the SDK.
if (!providers.gradleProperty("coreOnly").isPresent) {
    include(":app")
}
