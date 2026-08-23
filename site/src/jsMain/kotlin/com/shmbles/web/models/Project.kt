package com.shmbles.web.models

enum class ProjectRarity(val borderHex: String, val badgeBg: String, val badgeTextHex: String) {
    Legendary(borderHex = "#C8A258", badgeBg = "rgba(200, 162, 88, 0.16)", badgeTextHex = "#E7D6AF"),
    Epic(borderHex = "#A855F7", badgeBg = "rgba(168, 85, 247, 0.16)", badgeTextHex = "#D8B4FE"),
    Ascended(borderHex = "#00A78E", badgeBg = "rgba(0, 167, 142, 0.16)", badgeTextHex = "#4DE4CB")
}

enum class Project(
    val title: String,
    val rarity: ProjectRarity,
    val rarityLabel: String,
    val rarityLabelEs: String,
    val url: String,
    val tags: List<String>,
    val description: String,
    val descriptionEs: String
) {
    RaccoonKMP(
        title = "RaccoonKMP",
        rarity = ProjectRarity.Legendary,
        rarityLabel = "Legendary · KMP Client",
        rarityLabelEs = "Legendario · Cliente KMP",
        url = "https://github.com/Shmbles/RaccoonKMP",
        tags = listOf("Kotlin", "Compose Multiplatform", "Decompose", "WebSockets"),
        description = "Cross-platform multiplayer card game targeting Android, iOS, and Desktop JVM with shared UI, Decompose navigation, and real-time WebSocket sync.",
        descriptionEs = "Juego de cartas multijugador multiplataforma para Android, iOS y Desktop JVM con UI compartida, navegación Decompose y sincronización WebSocket en tiempo real."
    ),
    RaccoonServer(
        title = "RaccoonServer",
        rarity = ProjectRarity.Epic,
        rarityLabel = "Epic · Real-Time Backend",
        rarityLabelEs = "Épico · Backend Tiempo Real",
        url = "https://github.com/Shmbles/RaccoonServer",
        tags = listOf("Kotlin", "Ktor", "WebSockets", "StateFlow", "Docker"),
        description = "Real-time multiplayer game server built with Kotlin & Ktor featuring thread-safe room orchestration, reactive StateFlow pipelines, and containerized deployment.",
        descriptionEs = "Servidor multijugador en tiempo real construido con Kotlin y Ktor, orquestación segura de salas, flujos reactivos con StateFlow y despliegue en contenedores."
    ),
    AndresDiazPortfolio(
        title = "andres-diaz",
        rarity = ProjectRarity.Ascended,
        rarityLabel = "Ascended · Web Portfolio",
        rarityLabelEs = "Ascendido · Portafolio Web",
        url = "https://github.com/Shmbles/andres-diaz",
        tags = listOf("Kotlin/JS", "Kobweb", "Compose HTML", "Maestro E2E"),
        description = "Guild Wars 2-inspired personal portfolio compiled 100% from Kotlin to static web, verified with Kotlin/JS component tests and Maestro E2E flows across desktop & Android.",
        descriptionEs = "Portafolio personal inspirado en Guild Wars 2 compilado 100% desde Kotlin a web estática, verificado con tests Kotlin/JS y flujos E2E de Maestro en desktop y Android."
    );

    fun localizedRarity(lang: Language): String = if (lang == Language.ES) rarityLabelEs else rarityLabel
    fun localizedDescription(lang: Language): String = if (lang == Language.ES) descriptionEs else description
}
