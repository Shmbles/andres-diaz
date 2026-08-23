package com.shmbles.web.models

import com.shmbles.web.util.Res

enum class LogoTreatment {
    NativeDark,
    InvertLightBg,
    DarkBgBlend,
    GoldEngraved
}

enum class Company(
    val logo: String,
    val companyName: String,
    val role: String,
    val roleEs: String,
    val summary: String,
    val summaryEs: String,
    val logoTreatment: LogoTreatment,
    val darkBackground: Boolean = false,
    val isCurrent: Boolean = false
) {
    Pulppo(
        logo = Res.Image.pulppo,
        companyName = "Pulppo",
        role = "Android Developer",
        roleEs = "Desarrollador Android",
        summary = "PropTech mobile foundations & feature delivery.",
        summaryEs = "Bases móviles PropTech y entrega continua de features.",
        logoTreatment = LogoTreatment.NativeDark
    ),
    Kastech(
        logo = Res.Image.kastech,
        companyName = "Kastech",
        role = "Android Developer",
        roleEs = "Desarrollador Android",
        summary = "Enterprise Android engineering & clean integrations.",
        summaryEs = "Ingeniería Android empresarial e integraciones limpias.",
        logoTreatment = LogoTreatment.GoldEngraved
    ),
    Backbase(
        logo = Res.Image.backbase,
        companyName = "Backbase",
        role = "Android Developer",
        roleEs = "Desarrollador Android",
        summary = "Digital banking modules, security & scalable architecture.",
        summaryEs = "Módulos de banca digital, seguridad y arquitectura escalable.",
        logoTreatment = LogoTreatment.InvertLightBg
    ),
    Bineo(
        logo = Res.Image.bineo,
        companyName = "Bineo",
        role = "Android Developer",
        roleEs = "Desarrollador Android",
        summary = "Digital-first banking experiences in Kotlin.",
        summaryEs = "Experiencias de banca 100% digital en Kotlin.",
        logoTreatment = LogoTreatment.DarkBgBlend,
        darkBackground = true
    ),
    MercadoLibre(
        logo = Res.Image.mercadolibre,
        companyName = "MercadoLibre",
        role = "Software Engineer",
        roleEs = "Ingeniero de Software",
        summary = "High-scale mobile engineering, telemetry & reliability.",
        summaryEs = "Ingeniería móvil a gran escala, telemetría y confiabilidad.",
        logoTreatment = LogoTreatment.InvertLightBg,
        isCurrent = true
    );

    fun localizedRole(lang: Language): String = if (lang == Language.ES) roleEs else role
    fun localizedSummary(lang: Language): String = if (lang == Language.ES) summaryEs else summary
}
