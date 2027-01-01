import java.io.File
import org.gradle.api.initialization.resolve.RepositoriesMode

pluginManagement {
    repositories {
        maven {
            name = "sargaInstalled"
            url = uri(File(requireNotNull(System.getenv("SARGA_HOME")), "build-support/maven"))
            content { includeGroup("aurora.dreamiverse.sarga") }
        }
    }
    plugins {
        id("aurora.dreamiverse.sarga") version "0.1.0-SNAPSHOT"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven {
            name = "sargaInstalled"
            url = uri(File(requireNotNull(System.getenv("SARGA_HOME")), "build-support/maven"))
            content { includeGroup("aurora.dreamiverse.sarga") }
        }
    }
}

rootProject.name = "sarga-jungle-rascal"

include(
    ":design",
    ":environments:encounters:banana-grab",
    ":environments:encounters:egg-snatch",
    ":environments:encounters:honey-heist",
    ":environments:encounters:monkey-rescue",
    ":environments:encounters:rabbit-rescue",
    ":environments:forest:canopy-corridor",
    ":environments:forest:daylight",
    ":environments:forest:ground-corridor",
    ":environments:track:canopy:collectible-section",
    ":environments:track:endless-assembly",
    ":environments:track:ground:collectible-section",
    ":environments:track:ground:head-on-approach",
    ":environments:track:ground:sideways-crossing",
    ":environments:track:underpass",
    ":materials:animals",
    ":materials:collectibles",
    ":materials:effects",
    ":materials:hero",
    ":materials:pbr-foundation",
    ":materials:props",
    ":materials:terrain",
    ":materials:vegetation",
    ":materials:wood-and-vines",
    ":models:characters:animals:baby-monkey",
    ":models:characters:animals:bear",
    ":models:characters:animals:cheetah",
    ":models:characters:animals:deer",
    ":models:characters:animals:elephant",
    ":models:characters:animals:gorilla",
    ":models:characters:animals:ostrich",
    ":models:characters:animals:python",
    ":models:characters:animals:rabbit",
    ":models:characters:hero:accessories",
    ":models:characters:hero:assembly",
    ":models:characters:hero:body",
    ":models:characters:hero:clothing",
    ":models:characters:hero:head-and-hair",
    ":models:collectibles:fruit",
    ":models:collectibles:herbs:glowleaf",
    ":models:collectibles:herbs:goldenleaf",
    ":models:collectibles:herbs:leapleaf",
    ":models:collectibles:herbs:lureleaf",
    ":models:collectibles:herbs:timefern",
    ":models:collectibles:host-plants",
    ":models:effects:ambient-motion",
    ":models:effects:pickups-and-jump",
    ":models:forest:branches-and-deadwood",
    ":models:forest:terrain-surfaces",
    ":models:forest:trees-and-roots",
    ":models:forest:understory-and-ground-cover",
    ":models:forest:vines-and-foliage",
    ":models:props:banana-pile",
    ":models:props:honey-stash",
    ":models:props:nest-and-egg",
    ":models:track:canopy:ascent",
    ":models:track:canopy:connectors:centre-to-left",
    ":models:track:canopy:connectors:centre-to-right",
    ":models:track:canopy:connectors:left-to-centre",
    ":models:track:canopy:connectors:right-to-centre",
    ":models:track:canopy:descent",
    ":models:track:canopy:ground-underpass",
    ":models:track:canopy:vine-network",
    ":models:track:ground:connectors:centre-to-left",
    ":models:track:ground:connectors:centre-to-right",
    ":models:track:ground:connectors:left-to-centre",
    ":models:track:ground:connectors:right-to-centre",
    ":models:track:ground:forward",
    ":models:track:ground:left-curve",
    ":models:track:ground:right-curve",
    ":models:track:ground:staggered-paths",
    ":models:track:obstacles:fallen-trunk",
    ":models:track:obstacles:low-branch-roll",
    ":models:track:obstacles:low-branch-slide",
    ":models:track:obstacles:standing-tree",
    ":models:track:placement-anchors",
    ":models:track:terrain-shell",
)
