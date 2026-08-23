import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import kotlinx.html.link
import kotlinx.html.meta
import kotlinx.html.script
import kotlinx.html.unsafe

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
}

group = "com.shmbles.web"
version = "1.0-SNAPSHOT"

kobweb {
    app {
        index {
            description.set("Andres Diaz - Mobile Developer Portfolio")
            head.add {
                link(rel = "icon", type = "image/svg+xml", href = "favicon.svg")
                link(rel = "preconnect", href = "https://fonts.googleapis.com")
                link(rel = "preconnect", href = "https://fonts.gstatic.com") {
                    attributes["crossorigin"] = ""
                }
                link(
                    rel = "stylesheet",
                    href = "https://fonts.googleapis.com/css2?family=Cinzel:wght@600;700&family=Inter:ital,wght@0,400;0,500;0,600;0,700;1,400&display=swap"
                )
                meta(name = "og:title", content = "Andres Diaz | Mobile Developer") {
                    attributes["property"] = "og:title"
                }
                meta(name = "og:description", content = "Mobile Developer Portfolio - Android, Kotlin Multiplatform & Clean Architecture") {
                    attributes["property"] = "og:description"
                }
                meta(name = "og:type", content = "website") {
                    attributes["property"] = "og:type"
                }
                meta(name = "og:url", content = "https://shmbles.github.io/andres-diaz/") {
                    attributes["property"] = "og:url"
                }
                meta(name = "og:image", content = "https://shmbles.github.io/andres-diaz/og-image.png") {
                    attributes["property"] = "og:image"
                }
                meta(name = "og:image:width", content = "1200") {
                    attributes["property"] = "og:image:width"
                }
                meta(name = "og:image:height", content = "630") {
                    attributes["property"] = "og:image:height"
                }
                meta(name = "twitter:card", content = "summary_large_image")
                meta(name = "twitter:title", content = "Andres Diaz | Mobile Developer")
                meta(name = "twitter:description", content = "Mobile Developer Portfolio - Android, Kotlin Multiplatform & Clean Architecture")
                meta(name = "twitter:image", content = "https://shmbles.github.io/andres-diaz/og-image.png")
                script(type = "application/ld+json") {
                    unsafe {
                        raw(
                            """{"@context":"https://schema.org","@type":"Person","name":"Andrés Díaz","jobTitle":"Senior Android Developer","url":"https://shmbles.github.io/andres-diaz/","sameAs":["https://www.linkedin.com/in/andres-diaz-mobile-dev/","https://github.com/Shmbles"],"worksFor":{"@type":"Organization","name":"Mercado Libre"},"knowsAbout":["Kotlin","Android","Jetpack Compose","Kotlin Multiplatform","Clean Architecture","MVVM"]}"""
                        )
                    }
                }
            }
        }
    }
}

kotlin {
    configAsKobwebApplication("web", includeServer = false)

    sourceSets {
        jsMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.html.core)
            implementation(libs.kobweb.core)
            implementation(libs.kobweb.silk)
            implementation(libs.silk.icons.fa)
        }
        jsTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
