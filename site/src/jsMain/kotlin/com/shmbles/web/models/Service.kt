package com.shmbles.web.models

import com.shmbles.web.util.Constants.ANDROID_RESUME
import com.shmbles.web.util.Constants.ANDROID_RESUME_ES
import com.shmbles.web.util.Constants.ARCHITECTURE_PATTERN_RESUME
import com.shmbles.web.util.Constants.ARCHITECTURE_PATTERN_RESUME_ES
import com.shmbles.web.util.Constants.IOS_RESUME
import com.shmbles.web.util.Constants.IOS_RESUME_ES
import com.shmbles.web.util.Constants.METRICS_RESUME
import com.shmbles.web.util.Constants.METRICS_RESUME_ES
import com.shmbles.web.util.Constants.TESTING_RESUME
import com.shmbles.web.util.Constants.TESTING_RESUME_ES
import com.shmbles.web.util.Constants.TOOLS_RESUME
import com.shmbles.web.util.Constants.TOOLS_RESUME_ES
import com.shmbles.web.util.Res

enum class Service(
    val icon: String,
    val imageDesc: String,
    val title: String,
    val titleEs: String,
    val shortTitle: String,
    val shortTitleEs: String,
    val tier: String,
    val tierEs: String,
    val traitBonus: String,
    val traitBonusEs: String,
    val description: String,
    val descriptionEs: String
) {
    Android(
        icon = Res.Icon.android,
        imageDesc = "Android Icon",
        title = "Android Development",
        titleEs = "Desarrollo Android",
        shortTitle = "Android",
        shortTitleEs = "Android",
        tier = "Grandmaster · Core",
        tierEs = "Gran Maestro · Núcleo",
        traitBonus = "+20% UI Fluidity with Jetpack Compose & Flow",
        traitBonusEs = "+20% Fluidez UI con Jetpack Compose y Flow",
        description = ANDROID_RESUME,
        descriptionEs = ANDROID_RESUME_ES
    ),
    IOS(
        icon = Res.Icon.ios,
        imageDesc = "Apple Icon",
        title = "iOS Development",
        titleEs = "Colaboración iOS",
        shortTitle = "Cross-Platform",
        shortTitleEs = "Multiplataforma",
        tier = "Adept · Synergy",
        tierEs = "Adepto · Sinergia",
        traitBonus = "+15% API Contract Parity across Mobile Squads",
        traitBonusEs = "+15% Paridad de Contratos API entre Squads",
        description = IOS_RESUME,
        descriptionEs = IOS_RESUME_ES
    ),
    Architecture(
        icon = Res.Icon.architecture,
        imageDesc = "Architecture Icon",
        title = "Architecture and Patterns",
        titleEs = "Arquitectura y Patrones",
        shortTitle = "Architecture",
        shortTitleEs = "Arquitectura",
        tier = "Master · Foundation",
        tierEs = "Maestro · Base",
        traitBonus = "Unlocks Modularity & Zero-Coupling Aura",
        traitBonusEs = "Desbloquea Modularidad y Desacoplamiento",
        description = ARCHITECTURE_PATTERN_RESUME,
        descriptionEs = ARCHITECTURE_PATTERN_RESUME_ES
    ),
    Metrics(
        icon = Res.Icon.metrics,
        imageDesc = "Metrics Icon",
        title = "Metrics and Traceability",
        titleEs = "Métricas y Trazabilidad",
        shortTitle = "Telemetry",
        shortTitleEs = "Telemetría",
        tier = "Master · Vision",
        tierEs = "Maestro · Visión",
        traitBonus = "Reveals Production Bottlenecks in Real Time",
        traitBonusEs = "Detecta Cuellos de Botella en Tiempo Real",
        description = METRICS_RESUME,
        descriptionEs = METRICS_RESUME_ES
    ),
    Testing(
        icon = Res.Icon.testing,
        imageDesc = "Testing Icon",
        title = "Testing and Release",
        titleEs = "Testing y Lanzamientos",
        shortTitle = "Quality",
        shortTitleEs = "Calidad",
        tier = "Grandmaster · Shield",
        tierEs = "Gran Maestro · Escudo",
        traitBonus = "-40% Regression Risk on Production Rollouts",
        traitBonusEs = "-40% Riesgo de Regresiones en Producción",
        description = TESTING_RESUME,
        descriptionEs = TESTING_RESUME_ES
    ),
    Tools(
        icon = Res.Icon.tools,
        imageDesc = "Tools Icon",
        title = "Tools and Libraries",
        titleEs = "Herramientas y Librerías",
        shortTitle = "Arsenal",
        shortTitleEs = "Arsenal",
        tier = "Adept · Utility",
        tierEs = "Adepto · Utilidad",
        traitBonus = "Equips Rapid Delivery & Dependency Injection",
        traitBonusEs = "Equipa Entrega Ágil e Inyección de Dependencias",
        description = TOOLS_RESUME,
        descriptionEs = TOOLS_RESUME_ES
    );

    fun localizedTitle(lang: Language): String = if (lang == Language.ES) titleEs else title
    fun localizedShortTitle(lang: Language): String = if (lang == Language.ES) shortTitleEs else shortTitle
    fun localizedTier(lang: Language): String = if (lang == Language.ES) tierEs else tier
    fun localizedTraitBonus(lang: Language): String = if (lang == Language.ES) traitBonusEs else traitBonus
    fun localizedDescription(lang: Language): String = if (lang == Language.ES) descriptionEs else description
}
