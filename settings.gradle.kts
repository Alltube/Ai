pluginManagement {repositories {google() mavenCentral()
        gradlePluginPortal()
    }
}


{ repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS); repositories { google(); mavenCentral() } }
rootProject.name = "IceFishingAI"
include(":app")
