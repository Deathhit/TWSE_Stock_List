pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TWSE_Stock_List"
include(":app:twse_stock_list")
include(":core:singleton")
include(":core:twse_api")
include(":core:twse_database")
include(":core:twse_datastore")
include(":core:twse_ui")
include(":data:twse:stock")
include(":domain:twse")
include(":feature:twse:stock_detail")
include(":feature:twse:stock_list")