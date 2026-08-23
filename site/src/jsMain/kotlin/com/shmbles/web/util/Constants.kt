package com.shmbles.web.util

import com.shmbles.web.models.Language

object Constants {
    const val SECTION_WIDTH = 1920
    const val FONT_FAMILY = "Inter, -apple-system, BlinkMacSystemFont, sans-serif"
    const val FONT_DISPLAY = "Cinzel, Georgia, serif"
    const val GITHUB_PROJECTS = "https://github.com/Shmbles?tab=repositories"
    const val LINKEDIN = "https://www.linkedin.com/in/andres-diaz-mobile-dev/"
    const val EMAIL = "eadr1995@gmail.com"
    const val CV_PDF_EN = "cv_en.pdf"
    const val CV_PDF_ES = "cv_es.pdf"

    const val PROFESSION_BADGE = "Profession: Mobile Engineer (Android / KMP)"
    const val PROFESSION_BADGE_ES = "Profesión: Mobile Engineer (Android / KMP)"

    const val HERO_ROLE = "Mobile Developer · Lv. 80 Architect"
    const val HERO_ROLE_ES = "Mobile Developer · Arquitecto Nv. 80"

    const val GUILD_REP_BADGE = "[MELI] Guild Rep"
    const val GUILD_REP_BADGE_ES = "[MELI] Gremio Actual"

    val LOADOUT_ITEMS = listOf(
        "Main Hand" to "Kotlin / Java",
        "Off Hand" to "Jetpack Compose",
        "Armor Set" to "Clean Arch + MVVM",
        "Relic" to "Coroutines & Flow"
    )

    val LOADOUT_ITEMS_ES = listOf(
        "Arma Principal" to "Kotlin / Java",
        "Mano Secundaria" to "Jetpack Compose",
        "Armadura" to "Clean Arch + MVVM",
        "Reliquia" to "Coroutines & Flow"
    )

    val COMMANDER_CHIPS = listOf(
        "SOLID Mastery",
        "Team Synergy +15%",
        "End-to-End Ownership"
    )

    val COMMANDER_CHIPS_ES = listOf(
        "Maestría SOLID",
        "Sinergia en Equipo +15%",
        "Ownership End-to-End"
    )

    const val RESUME =
        "Software Developer with strong proficiency in Java and Kotlin, experienced in applying SOLID principles and design patterns (creational and behavioral) to build efficient, scalable, and maintainable systems. Solid understanding of software architecture and a commitment to delivering high-quality solutions. Recognized for problem-solving skills, effective communication, and teamwork. Passionate about continuous learning, collaboration, and achieving results through clear objectives and timely execution."

    const val RESUME_ES =
        "Desarrollador de Software con sólida experiencia en Java y Kotlin, aplicando principios SOLID y patrones de diseño (creacionales y de comportamiento) para construir sistemas eficientes, escalables y mantenibles. Fuerte dominio de arquitectura móvil, compromiso con la calidad y enfoque en trabajo en equipo, aprendizaje continuo y entrega oportuna de resultados."

    const val WHY_ME =
        "You should consider hiring me not only for my technical proficiency, but because I bring a mindset focused on solving real problems, delivering value, and continuously improving both the product and the team. I thrive in collaborative environments where knowledge-sharing and constructive feedback are part of the culture, and I take ownership of my work from start to finish. I’m not just looking to write code. I’m committed to contributing to meaningful solutions, learning from challenges, and helping the team succeed as a whole."

    const val WHY_ME_ES =
        "Deberías considerarme no solo por mi capacidad técnica, sino por una mentalidad enfocada en resolver problemas reales, aportar valor y mejorar continuamente tanto el producto como al equipo. Disfruto entornos colaborativos donde compartir conocimiento y dar feedback constructivo es parte de la cultura, y asumo ownership de principio a fin para ayudar a que todo el equipo gane."

    // Service Resume (EN)
    const val ANDROID_RESUME =
        "Extensive experience in Android development using Kotlin and Java, leveraging Jetpack Compose, Android SDK, Room, Retrofit, Coroutines, Flow, and MVVM architecture to build scalable and maintainable mobile applications."
    const val IOS_RESUME =
        "Although not an iOS developer, I’ve collaborated closely with iOS teams in cross-platform projects, aligning feature behavior, API contracts, and architectural decisions to ensure consistent experiences across platforms."
    const val ARCHITECTURE_PATTERN_RESUME =
        "Proficient in Clean Architecture, MVVM, and MVP. Strong grasp of SOLID principles and use of design patterns including Singleton, Factory, Builder, Adapter, and Observer to create modular and testable codebases."
    const val METRICS_RESUME =
        "Experienced in tracking app performance and behavior using Datadog, RUM, Kibana, and Tableau. Skilled at integrating telemetry to support decision-making and maintain app reliability in production environments."
    const val TESTING_RESUME =
        "Hands-on experience with Bugsnag, New Relic, and internal tools for crash reporting, user monitoring, and early issue detection. Involved in release pipelines, experimental rollouts, and continuous delivery workflows to ensure quality and reduce regressions."
    const val TOOLS_RESUME =
        "Daily use of tools such as Git, Room, Retrofit, Koin, RxJava, Coroutines, LiveData, ViewModel, Flow, Espresso, and app flavors. Strong focus on clean code, modularization, and continuous improvement."

    // Service Resume (ES)
    const val ANDROID_RESUME_ES =
        "Amplia experiencia en desarrollo Android con Kotlin y Java, usando Jetpack Compose, Android SDK, Room, Retrofit, Coroutines, Flow y arquitectura MVVM para construir aplicaciones móviles escalables y mantenibles."
    const val IOS_RESUME_ES =
        "Aunque mi foco es Android/KMP, he colaborado estrechamente con equipos iOS en proyectos multiplataforma, alineando comportamiento de features, contratos de API y decisiones de arquitectura para ofrecer experiencias consistentes."
    const val ARCHITECTURE_PATTERN_RESUME_ES =
        "Dominio de Clean Architecture, MVVM y MVP. Sólida base en principios SOLID y patrones de diseño (Singleton, Factory, Builder, Adapter y Observer) para crear bases de código modulares y testables."
    const val METRICS_RESUME_ES =
        "Experiencia midiendo rendimiento y comportamiento con Datadog, RUM, Kibana y Tableau. Especializado en instrumentar telemetría para respaldar decisiones de producto y mantener la estabilidad en producción."
    const val TESTING_RESUME_ES =
        "Experiencia práctica con Bugsnag, New Relic y herramientas internas para crash reporting, monitoreo de usuarios y detección temprana de fallos, participando en pipelines de release, rollouts experimentales y entrega continua."
    const val TOOLS_RESUME_ES =
        "Uso diario de Git, Room, Retrofit, Koin, RxJava, Coroutines, LiveData, ViewModel, Flow, Espresso y app flavors, con fuerte foco en código limpio, modularización y mejora continua."

    fun professionBadge(lang: Language) = if (lang == Language.ES) PROFESSION_BADGE_ES else PROFESSION_BADGE
    fun heroRole(lang: Language) = if (lang == Language.ES) HERO_ROLE_ES else HERO_ROLE
    fun guildRepBadge(lang: Language) = if (lang == Language.ES) GUILD_REP_BADGE_ES else GUILD_REP_BADGE
    fun loadoutItems(lang: Language) = if (lang == Language.ES) LOADOUT_ITEMS_ES else LOADOUT_ITEMS
    fun commanderChips(lang: Language) = if (lang == Language.ES) COMMANDER_CHIPS_ES else COMMANDER_CHIPS
    fun resume(lang: Language) = if (lang == Language.ES) RESUME_ES else RESUME
    fun whyMe(lang: Language) = if (lang == Language.ES) WHY_ME_ES else WHY_ME
    fun cvPdf(lang: Language) = if (lang == Language.ES) CV_PDF_ES else CV_PDF_EN
}

object Res {
    object Image {
        const val main = "main_image.webp"
        const val about = "commander_crest.svg"
        // Company logos
        const val pulppo = "pulppo_logo.svg"
        const val kastech = "kastech_logo.webp"
        const val backbase = "backbase_logo.webp"
        const val bineo = "bineo_logo.webp"
        const val mercadolibre = "mercadolibre_logo.webp"
    }

    object Icon {
        const val android = "android_icon.svg"
        const val ios = "ios_icon.svg"
        const val testing = "testing_icon.svg"
        const val metrics = "metrics_icon.svg"
        const val tools = "tools_icon.svg"
        const val architecture = "architecture_icon.svg"
    }
}
