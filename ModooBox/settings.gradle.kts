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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://devrepo.kakao.com/nexus/content/groups/public/") }
    }
}

rootProject.name = "ModooBox"
include(":app")
include(":core")
include(":data")
include(":domain")
include(":feature")
include(":feature:signin")
include(":feature:onboarding")
include(":feature:search")
include(":feature:myteam")
include(":feature:settings")
include(":core:common")
include(":core:designsystem")
include(":core:utils")
include(":core:utils:feature")
include(":feature:gallery")
