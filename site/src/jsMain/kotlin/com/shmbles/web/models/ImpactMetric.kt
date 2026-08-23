package com.shmbles.web.models

enum class ImpactMetric(
    val value: String,
    val label: String,
    val labelEs: String,
    val detail: String,
    val detailEs: String
) {
    Fps(
        value = "60 FPS",
        label = "Sustained UI Rendering",
        labelEs = "Renderizado UI Sostenido",
        detail = "Compose Compiler Metrics & ImmutableList",
        detailEs = "Compose Compiler Metrics e ImmutableList"
    ),
    Recomposition(
        value = "-85%",
        label = "Fewer Recompositions",
        labelEs = "Menos Recomposiciones",
        detail = "Deferred state reads to Layout phase",
        detailEs = "Lecturas diferidas a fase de Layout"
    ),
    BuildTime(
        value = "-75%",
        label = "Faster Gradle Builds",
        labelEs = "Builds Gradle Más Rápidos",
        detail = "90s → <22s via modularization",
        detailEs = "90s → <22s con modularización"
    ),
    Stability(
        value = "99.5%+",
        label = "Crash-Free Sessions",
        labelEs = "Sesiones Sin Caídas",
        detail = "Datadog RUM, Bugsnag & New Relic",
        detailEs = "Datadog RUM, Bugsnag y New Relic"
    );

    fun localizedLabel(lang: Language): String = if (lang == Language.ES) labelEs else label
    fun localizedDetail(lang: Language): String = if (lang == Language.ES) detailEs else detail
}
