plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
rootProject.name = "aga_editor"

includeBuild("../compilation_util")
includeBuild("../rendering_util")
includeBuild("../gui_util")