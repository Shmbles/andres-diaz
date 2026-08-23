package com.shmbles.web.models

import org.jetbrains.compose.web.css.CSSSizeValue
import org.jetbrains.compose.web.css.CSSUnit
import org.jetbrains.compose.web.css.percent

enum class Skill(
    val title: String,
    val titleEs: String,
    val percentage: CSSSizeValue<CSSUnit.percent>
) {
    Resilience(
        title = "Resilience",
        titleEs = "Resiliencia",
        percentage = 90.percent
    ),
    Accountable(
        title = "Accountable",
        titleEs = "Responsabilidad",
        percentage = 90.percent
    ),
    HardWorking(
        title = "Hard Working",
        titleEs = "Dedicación",
        percentage = 80.percent
    ),
    Value(
        title = "Value for Money",
        titleEs = "Aporte de Valor",
        percentage = 85.percent
    ),
    Creative(
        title = "Creative",
        titleEs = "Creatividad",
        percentage = 75.percent
    );

    fun localizedTitle(lang: Language): String = if (lang == Language.ES) titleEs else title
}
